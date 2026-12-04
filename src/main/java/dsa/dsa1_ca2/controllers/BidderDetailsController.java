package dsa.dsa1_ca2.controllers;

import dsa.dsa1_ca2.models.AuctionLot;
import dsa.dsa1_ca2.models.Bidder;
import dsa.dsa1_ca2.models.View;

public class BidderDetailsController extends Controller{
    private Bidder bidder;

    // FXML components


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
}
