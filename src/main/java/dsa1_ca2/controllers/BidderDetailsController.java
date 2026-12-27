package dsa1_ca2.controllers;

import dsa1_ca2.run.HelloApplication;
import dsa1_ca2.models.AuctionLot;
import dsa1_ca2.models.Bid;
import dsa1_ca2.models.Bidder;
import dsa1_ca2.models.View;
import dsa1_ca2.utils.LinkedList;
import dsa1_ca2.utils.Utilities;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.shape.FillRule;
import javafx.scene.shape.SVGPath;

import java.time.format.DateTimeFormatter;

import static dsa1_ca2.models.DataStorage.auctionLotsAPI;
import static dsa1_ca2.models.DataStorage.lastView;

public class BidderDetailsController extends Controller{
    private Bidder bidder;

    // FXML components
    // data display
    @FXML
    private VBox dataVB;
    @FXML
    private Label bidderNameLabel;
    @FXML
    private Label phoneLabel;
    @FXML
    private Label emailLabel;
    @FXML
    private Label addressLabel;
    @FXML
    private Button editButton;

    // edit form
    private VBox editVB;

    // table
    @FXML
    private TableView<Bid> bidsTable;
    @FXML
    private TableColumn<Bid, String> bidDateTimeColumn;
    @FXML
    private TableColumn<Bid, Double> bidAmountColumn;
    @FXML
    private TableColumn<Bid, String> bidLotColumn;
    @FXML
    private TableColumn<Bid, SVGPath> bidWonColumn;
    @FXML
    private TableColumn<Bid, Button> bidDelColumn;

    @Override
    public void initView() {
        initView(bidder);
    }

    @Override
    public void initView(AuctionLot lot) {
        initView(bidder);
    }

    @Override
    public void initView(Bidder bidder) {
        this.bidder=bidder;
        view=new View(View.Page.BIDDER_DETAILS, bidder);

        bidderNameLabel.setText(bidder.getName());
        phoneLabel.setText(bidder.getPhone());
        emailLabel.setText(bidder.getEmail());
        addressLabel.setText(bidder.getAddress());

        // set value factories
        bidDateTimeColumn.setCellValueFactory(d-> new SimpleStringProperty(d.getValue().getDateTimePlaced().format(DateTimeFormatter.ofPattern("HH:mm:ss yyyy-MM-dd"))));
        bidAmountColumn.setCellValueFactory(d-> new SimpleObjectProperty<>(d.getValue().getAmount()));
        bidLotColumn.setCellValueFactory(d-> new SimpleStringProperty(d.getValue().getLot()));
        bidWonColumn.setCellValueFactory(d -> {
            SVGPath yes = new SVGPath();
            yes.setContent("M22 12C22 17.5228 17.5228 22 12 22C6.47715 22 2 17.5228 2 12C2 6.47715 6.47715 2 12 2C17.5228 2 22 6.47715 22 12ZM16.0303 8.96967C16.3232 9.26256 16.3232 9.73744 16.0303 10.0303L11.0303 15.0303C10.7374 15.3232 10.2626 15.3232 9.96967 15.0303L7.96967 13.0303C7.67678 12.7374 7.67678 12.2626 7.96967 11.9697C8.26256 11.6768 8.73744 11.6768 9.03033 11.9697L10.5 13.4393L12.7348 11.2045L14.9697 8.96967C15.2626 8.67678 15.7374 8.67678 16.0303 8.96967Z");
            yes.setFillRule(FillRule.EVEN_ODD);
            return new SimpleObjectProperty<>(d.getValue().isWinner() ? yes : null);
        });
        bidDelColumn.setCellValueFactory(d -> {
            SVGPath no = new SVGPath();
            no.setContent("M12.12 10l3.53 3.53-2.12 2.12L10 12.12l-3.54 3.54-2.12-2.12L7.88 10 4.34 6.46l2.12-2.12L10 7.88l3.54-3.53 2.12 2.12z");
            Button button = new Button("", no);
            button.setOnAction(this::withdrawBid);
            return auctionLotsAPI.findLot(d.getValue().getLot()).isSold() ? null : new SimpleObjectProperty<>(button);
        });

        // init table
        LinkedList<Bid> bids = auctionLotsAPI.getBids(bidder.getName());
        bids= bids==null||bids.size()==0 ? new LinkedList<>() : bids.quickSort((a,b) -> Math.toIntExact(Math.round(a.getAmount() - b.getAmount()))*-1,0, bids.size()-1);
        bidsTable.setItems(bids.customListToObservable());
    }

    public void edit(ActionEvent event){
        HBox ebParent = ((HBox) editButton.getParent());
        ebParent.getChildren().remove(editButton);

        VBox vb = (VBox) dataVB.getParent();

        TextField editName = new TextField();
        editName.setText(bidder.getName());
        editName.setPromptText("Name");
        editName.setOnKeyPressed(this::verifyLength);
        editName.setId("editName");

        TextField editPhone = new TextField();
        editPhone.setText(bidder.getPhone());
        editPhone.setPromptText("Phone");
        editPhone.setOnKeyPressed(this::verifyPhone);
        editPhone.setId("editPhone");

        formSubmitWarning = new Label("Email address must be valid!");

        TextField editEmail = new TextField();
        editEmail.setText(bidder.getEmail());
        editEmail.setPromptText("Email");
        editEmail.setOnKeyPressed(this::verifyEmail);

        TextField editAddr = new TextField();
        editAddr.setText(bidder.getAddress());
        editAddr.setPromptText("Address");
        editAddr.setOnKeyPressed(this::verifyLength);
        editAddr.setId("editAddr");

        Button editSubmit = new Button("Save Changes");
        editSubmit.setDefaultButton(true);
        editSubmit.setOnAction(e -> {
            bidder.setName(verifyTextInput(editName) ? editName.getText().trim() : bidder.getName());
            bidder.setPhone(verifyTextInput(editPhone) ? editPhone.getText().trim() : bidder.getPhone());
            bidder.setEmail(verifyTextInput(editEmail)&& Utilities.isEmail(editEmail.getText()) ? editEmail.getText() : bidder.getEmail());
            bidder.setAddress(verifyTextInput(editAddr) ? editAddr.getText() : bidder.getAddress());
            vb.getChildren().remove(editVB);
            ebParent.getChildren().add(1, editButton);
            initView(bidder);
        });

        Button editCancel = new Button("Cancel");
        editCancel.setCancelButton(true);
        editCancel.setOnAction(e -> {
            vb.getChildren().remove(editVB);
            ebParent.getChildren().add(1, editButton);
        });

        HBox buttonHB = new HBox(5, editSubmit, editCancel);
        buttonHB.setAlignment(Pos.CENTER);

        editVB = new VBox(5, editName, editPhone, editEmail, editAddr, buttonHB, formSubmitWarning);
        editVB.setAlignment(Pos.CENTER);

        vb.getChildren().add(1, editVB);
    }

    public void selectBid(MouseEvent event){
        if(event.getSource() instanceof Button){
            return;
        }
        Bid b = bidsTable.getSelectionModel().getSelectedItem();
        if(b!=null){
            AuctionLot lot = auctionLotsAPI.findLot(b.getLot());
            if(lot!=null){
                lastView=view;
                HelloApplication.switchView("lot-details-view.fxml", lot);
            } else showAlert(Alert.AlertType.ERROR, "Selection Error", "Lot not found", "Could not find lot matching name: " + b.getLot() + " in system.");
        }
    }

    public void withdrawBid(ActionEvent event){
        Bid bid = ((TableCell<Bid, Button>) ((Button) event.getSource()).getParent()).getTableRow().getItem();
        if(bid!=null){
            AuctionLot lot = auctionLotsAPI.findLot(bid.getLot());
            if(lot!=null) {
                lot.getBids().remove(bid);
                initView(bidder);
            }
        }
    }
}
