package dsa.dsa1_ca2.models;

import dsa.dsa1_ca2.controllers.AuctionLotsAPI;
import dsa.dsa1_ca2.controllers.BiddersAPI;

public class DataStorage {
    public static AuctionLotsAPI auctionLotsAPI = new AuctionLotsAPI();
    public static BiddersAPI biddersAPI = new BiddersAPI();
    public static View lastView;
    public AuctionLotsAPI savedLots;
    public BiddersAPI savedBidders;

    public void save(){
        savedLots = auctionLotsAPI;
        savedBidders = biddersAPI;
    }

    public static void reset(){
        auctionLotsAPI.reset();
        biddersAPI.reset();
    }
}