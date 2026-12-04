package dsa.dsa1_ca2.controllers;

import dsa.dsa1_ca2.models.AuctionLot;
import dsa.dsa1_ca2.models.Bid;
import dsa.dsa1_ca2.models.Bidder;
import dsa.dsa1_ca2.models.View;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.shape.SVGPath;

public class BidderDetailsController extends Controller{
    private Bidder bidder;

    // FXML components
    // data display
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
    }

    public void edit(ActionEvent event){
        // TO-DO: CREATE EDIT FORM & IMPLEMENT EDIT
    }
}
