package dsa1_ca2.controllers;

import dsa1_ca2.run.HelloApplication;
import dsa1_ca2.models.AuctionLot;
import dsa1_ca2.models.Bid;
import dsa1_ca2.models.Bidder;
import dsa1_ca2.models.View;
import dsa1_ca2.utils.LinkedList;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.SVGPath;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

import static dsa1_ca2.models.DataStorage.*;

public class LotDetailsController extends Controller{
    private AuctionLot lot;
    private LinkedList<Bid> bids; // used to avoid repeatedly sorting a complete bid list
                                    // instead, additions are made both to the lot's bid list (data storage)
                                    // and prepended to this list (data display)
                                    // so the data stays sorted by time & amount without excessive overhead (trading memory for speed)

    // FXML Components
    // info display
    @FXML
    private HBox headerHB;
    private Button sellButton;
    @FXML
    private Label lotNameLabel;
    @FXML
    private ImageView lotImgView;
    @FXML
    private Label lotTypeLabel;
    @FXML
    private Label lotStatusLabel;
    @FXML
    private Label lotDescriptionLabel;
    @FXML
    private Label doOLabel;
    @FXML
    private Label askingPriceLabel;
    @FXML
    private HBox winningBidLabelHBox;
    @FXML
    private Label winningBidLabel;
    @FXML
    private HBox saleTimeLabelHBox;
    @FXML
    private Label saleTimeLabel;
    @FXML
    private Button editButton;

    // edit form
    private VBox editVB;

    // make bid
    @FXML
    private Button addBidButton;
    private VBox bidForm;
    private Spinner<Double> amtSpinner;
    private ChoiceBox<Bidder> bidderCB;

    // table
    @FXML
    private TableView<Bid> bidsTable;
    @FXML
    private TableColumn<Bid, String> bidDateTimeColumn;
    @FXML
    private TableColumn<Bid, Double> bidAmountColumn;
    @FXML
    private TableColumn<Bid, String> bidBidderColumn;
    @FXML
    private TableColumn<Bid, Button> bidDelColumn;

    @Override
    public void initView() {
        initView(lot);
    }

    @Override
    public void initView(AuctionLot lot) {
        this.lot=lot;
        view=new View(View.Page.LOT_DETAILS, lot);

        sellButton=new Button("Sell");
        sellButton.setOnAction(this::sell);
        sellButton.setFont(Font.font(sellButton.getFont().getFamily(), FontWeight.BOLD, 14));

        // sorts bids list only if list not initialized yet
        bids= bids==null||bids.size()==0 ? new LinkedList<>() : lot.getBidsList(Comparable::compareTo);

        if(!lot.isSold()&&bids!=null&&bids.size()>0){
            headerHB.getChildren().remove(sellButton);
            headerHB.getChildren().add(sellButton);
        }

        // set display text/nodes
        lotNameLabel.setText(lot.getName());
        lotTypeLabel.setText(lot.getType());
        lotStatusLabel.setText(lot.isSold() ? "Sold" : "Not Sold");
        lotStatusLabel.setTextFill(lot.isSold() ? Color.rgb(84,7,2) : Color.rgb(0,0,0));
        lotDescriptionLabel.setText(lot.getDescription());
        doOLabel.setText(lot.getDateOfOrigin().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        askingPriceLabel.setText(String.valueOf(lot.getAskingPrice()));
        winningBidLabelHBox.setVisible(lot.isSold());
        winningBidLabel.setText(lot.isSold() ? String.valueOf(lot.getFinalPrice()) : "");
        saleTimeLabelHBox.setVisible(lot.isSold());
        saleTimeLabel.setText(lot.isSold() ? lot.getDateTimeOfSale().format(DateTimeFormatter.ofPattern("HH:mm:ss yyyy-MM-dd")) : "");
        try {
            lotImgView=new ImageView(lot.getImageURL());
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error: Image Not Displayed", "Image could not be displayed", e.toString());
        }

        // set column value factories
        bidDateTimeColumn.setCellValueFactory(d-> new SimpleStringProperty(d.getValue().getDateTimePlaced().format(DateTimeFormatter.ofPattern("HH:mm:ss yyyy-MM-dd"))));
        bidAmountColumn.setCellValueFactory(d-> new SimpleObjectProperty<>(d.getValue().getAmount()));
        bidBidderColumn.setCellValueFactory(d-> new SimpleStringProperty(d.getValue().getBidder()));
        bidDelColumn.setCellValueFactory(d -> {
            SVGPath no = new SVGPath();
            no.setContent("M12.12 10l3.53 3.53-2.12 2.12L10 12.12l-3.54 3.54-2.12-2.12L7.88 10 4.34 6.46l2.12-2.12L10 7.88l3.54-3.53 2.12 2.12z");
            Button button = new Button("", no);
            button.setOnAction(this::withdrawBid);
            return new SimpleObjectProperty<>(button);
        });

        // init table
        bidsTable.setItems(bids.customListToObservable());
        bidsTable.setPlaceholder(new Label("No bids have been placed on this lot!"));

        addBidButton.setVisible(!lot.isSold());
        addBidButton.setDisable(lot.isSold());
    }

    @Override
    public void initView(Bidder bidder) {
        initView(lot);
    }

    public void addBid(ActionEvent event){
        if(!verifyForm(event)) {
            clearForm(event);
            return;
        }
        // add bid to lot hashtable AND this.bids
        Bid bid = new Bid(bidderCB.getValue(), lot, amtSpinner.getValue(), LocalDateTime.now());
        bids.prepend(bid);
        lot.addBid(bid);

        clearForm(event);
        initView();
    }

    public void withdrawBid(ActionEvent event){
        Bid bid = ((TableCell<Bid, Button>) ((Button) event.getSource()).getParent()).getTableRow().getItem();
        if(bid!=null){
            bids.delete(bid);
            lot.getBids().remove(bid);
        }
    }

    public void withdrawLot(ActionEvent event){
        Alert a = new Alert(Alert.AlertType.CONFIRMATION);
        a.setTitle("Withdraw Lot");
        a.setHeaderText("Are you sure you want to withdraw this lot? This action cannot be undone.");
        Optional<ButtonType> response = a.showAndWait();
        if(response.isPresent() && response.get().getButtonData().isDefaultButton()) {
            auctionLotsAPI.removeLot(lot);
            lastView=null;
            HelloApplication.switchView("lots-list-view.fxml");
        }
    }

    public void sell(ActionEvent event){
        if(bids.size()==0) return;
        Bid bid = lot.getHighestBid();
        bid.setWinner(true);
        lot.setDateTimeOfSale(LocalDateTime.now());
        lot.setFinalPrice(bid.getAmount());
        lot.setSold(true);
        winningBidLabel.setText(String.valueOf(bid.getAmount()));
        winningBidLabelHBox.setVisible(true);
        saleTimeLabel.setText(lot.getDateTimeOfSale().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
        saleTimeLabelHBox.setVisible(true);
        headerHB.getChildren().remove(sellButton);
        initView(lot);
    }

    @Override
    public boolean verifyForm(ActionEvent event){
        Bid b =lot.getHighestBid();
        return amtSpinner.getValue()>(b==null? 0 : b.getAmount()) && bidderCB.getValue()!=null;
    }

    @Override
    public void clearForm(ActionEvent event){
        VBox vb = ((VBox) ((VBox) lotNameLabel.getScene().getRoot()).getChildren().getLast());
        vb.getChildren().remove(bidForm);
        bidForm=null;
    }

    public void initBidForm(ActionEvent event){
        clearForm(event);

        amtSpinner = new Spinner<>();
        Bid b =lot.getHighestBid();
        double min = b==null? 0 : b.getAmount();
        amtSpinner.setValueFactory(new SpinnerValueFactory.DoubleSpinnerValueFactory(min, 999999.99, min, 50));
        amtSpinner.setEditable(true);
        HBox amtHB = new HBox(5, new Label("Amount: €"), amtSpinner);
        amtHB.setAlignment(Pos.CENTER);
        bidderCB = new ChoiceBox<>(biddersAPI.getBiddersList().customListToObservable());
        HBox bidderHB = new HBox(5, new Label("Bidder:"), bidderCB);
        bidderHB.setAlignment(Pos.CENTER);
        Button submitBid = new Button("Submit");
        submitBid.setOnAction(this::addBid);
        bidForm = new VBox(5, amtHB, bidderHB, submitBid);
        bidForm.setAlignment(Pos.CENTER);

        VBox vb = ((VBox) ((VBox) lotNameLabel.getScene().getRoot()).getChildren().getLast());
        vb.getChildren().add(3, bidForm);
    }

    public void selectBid(MouseEvent event){
        if(event.getSource() instanceof Button){
            return;
        }
        String name = bidsTable.getSelectionModel().getSelectedItem().getBidder();
        Bidder bidder = biddersAPI.findBidder(name);
        if(bidder!=null){
            lastView=view;
            HelloApplication.switchView("bidder-details-view.fxml", bidder);
        } else showAlert(Alert.AlertType.ERROR, "Selection Error", "Bidder not found", "Could not find bidder matching name: " + name + " in system.");
    }

    public void edit(ActionEvent event){
        HBox ebParent = ((HBox) editButton.getParent());
        ebParent.getChildren().remove(editButton);

        VBox vb = (VBox) headerHB.getParent();

        TextField editName = new TextField();
        editName.setPromptText("Lot Name");
        editName.setText(lot.getName());
        editName.setOnKeyPressed(this::verifyLength);

        ChoiceBox<String> editType = new ChoiceBox<>(auctionLotsAPI.getLotTypes().customListToObservable());
        editType.setValue(lot.getType());

        Spinner<Double> editPrice = new Spinner<>();
        editPrice.setValueFactory(new SpinnerValueFactory.DoubleSpinnerValueFactory(0.0, 999999.99, 0, 50));
        editPrice.getValueFactory().setValue(lot.getAskingPrice());
        editPrice.setPromptText("Asking Price");

        DatePicker editDate = new DatePicker(lot.getDateOfOrigin());

        HBox hb = new HBox(5, editPrice, editDate);
        hb.setAlignment(Pos.CENTER);

        TextArea editDesc = new TextArea();
        editDesc.setText(lot.getDescription());
        editDesc.setPromptText("Description");
        editDesc.setWrapText(true);
        editDesc.setOnKeyPressed(this::verifyLength);

        Button editSubmit = new Button("Save Changes");
        editSubmit.setDefaultButton(true);
        editSubmit.setOnAction(e -> {
            lot.setName(verifyTextInput(editName) ? editName.getText().trim() : lot.getName());
            lot.setType((editType.getValue()==null || editType.getValue().isBlank()) ? lot.getType() : editType.getValue());
            lot.setAskingPrice((editPrice.getValue()==null) ? lot.getAskingPrice() : editPrice.getValue());
            lot.setDateOfOrigin((editDate.getValue()==null || LocalDate.now().isBefore(editDate.getValue())) ? lot.getDateOfOrigin() : editDate.getValue());
            lot.setDescription(verifyTextInput(editDesc) ? editDesc.getText() : lot.getDescription());
            vb.getChildren().remove(editVB);
            ebParent.getChildren().add(editButton);
            initView(lot);
        });

        Button editCancel = new Button("Cancel");
        editCancel.setCancelButton(true);
        editSubmit.setOnAction(e -> {
            vb.getChildren().remove(editVB);
            ebParent.getChildren().add(editButton);
        });

        HBox buttonHB = new HBox(5, editSubmit, editCancel);
        buttonHB.setAlignment(Pos.CENTER);

        editVB = new VBox(5, editName, editType, hb, editDesc, buttonHB);
        editVB.setAlignment(Pos.CENTER);

        vb.getChildren().add(1, editVB);
    }
}
