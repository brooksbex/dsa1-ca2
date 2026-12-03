package dsa.dsa1_ca2.controllers;

import dsa.dsa1_ca2.models.AuctionLot;
import dsa.dsa1_ca2.models.Bid;
import dsa.dsa1_ca2.models.Bidder;
import dsa.dsa1_ca2.models.View;
import dsa.dsa1_ca2.utils.LinkedList;
import javafx.event.ActionEvent;

public class LotDetailsController extends Controller{
    private AuctionLot lot;
    private LinkedList<Bid> bids; // used to avoid repeatedly sorting a complete bid list
                                    // instead, additions are made both to the lot's bid list (data storage)
                                    // and prepended to this list (data display)
                                    // so the data stays sorted by time & amount without excessive overhead (trading memory for speed)

    @Override
    public void initView() {
        initView(lot);
        bids= bids==null? lot.getBidsList(Comparable::compareTo) : bids;
    }

    @Override
    public void initView(AuctionLot lot) {
        this.lot=lot;
        view=new View(View.Page.LOT_DETAILS, lot);
    }

    @Override
    public void initView(Bidder bidder) {
        initView(lot);
    }

    public void addBid(ActionEvent event){
        if(!verifyForm(event)) return;

        // add bid to lot hashtable AND this.bids

        clearForm(event);
        initView();
    }

    @Override
    public boolean verifyForm(ActionEvent event){
        // include making sure the bid offer is > the current highest bid
    }
}
