package dsa.dsa1_ca2.controllers;

import dsa.dsa1_ca2.models.AuctionLot;
import dsa.dsa1_ca2.models.Bid;
import dsa.dsa1_ca2.utils.HashTable;
import dsa.dsa1_ca2.utils.LinkedList;
import dsa.dsa1_ca2.utils.Utilities;

public class AuctionLotsAPI {
    private HashTable<AuctionLot> auctionLots = new HashTable<>(10);
    private LinkedList<String> lotTypes = new LinkedList<>();
    private int nextBidID = 1;
    private int nextLotID = 1;

    // Constructor
    public AuctionLotsAPI(){
        defaultLotTypes();
    }

    // Getters & Setters
    public int getNextBidID(){
        return nextBidID++;
    }

    public int getNextLotID(){return nextLotID++;}

    public void decrementBidID(){
        nextBidID--;
    }

    public void decrementLotID(){nextLotID--;}

    public void setNextBidID(){
        LinkedList<Bid> bids = getAllBids();
        if(bids==null) return;
        for(Bid bid : bids){
            if(bid.getID()>=nextBidID) nextBidID=1+bid.getID();
        }
    }

    public void setNextLotID(){
            for (AuctionLot lot : auctionLots.getAll()) {
                if(lot.getID()>=nextLotID) nextLotID=1+lot.getID();
            }
    }

    public HashTable<AuctionLot> getAuctionLots() {
        return auctionLots;
    }

    public void setAuctionLots(HashTable<AuctionLot> auctionLots) {
        this.auctionLots = auctionLots;
    }

    public LinkedList<String> getLotTypes() {
        return lotTypes;
    }

    public void setLotTypes(LinkedList<String> lotTypes) {
        this.lotTypes = lotTypes;
    }

    public void addLotType(String type){
        Utilities.addSkipDuplicates(lotTypes, type);
    }

    // TO DO -- add more default types
    public void defaultLotTypes(){
        lotTypes = new LinkedList<String>().add("Furniture").add("Ceramics").add("Upholstery");
    }

    public LinkedList<Bid> getAllBids(){
        LinkedList<Bid> bids = new LinkedList<>();
            for (AuctionLot lot : auctionLots.getAll()) {
                bids.add(lot.getBidsList());
            }
        return bids;
    }

    // returns list of bids associated with a specific bidder
    public LinkedList<Bid> getBids(int bidderID){
        LinkedList<Bid> bids = new LinkedList<>();
        for(Bid bid : getAllBids()){
            if(bidderID==bid.getBidderID()) bids.add(bid);
        }
        return bids;
    }

    public void reset(){
        nextLotID=1;
        nextBidID=1;
        auctionLots=new HashTable<>(10);
        // TO DO -- ADD MORE DEFAULT LOT TYPES
        defaultLotTypes();
    }

    public void addLot(AuctionLot lot){
        auctionLots.add(lot);
    }

    public AuctionLot removeLot(AuctionLot lot){return auctionLots.remove(lot);}

    public AuctionLot findLot(int id){
        LinkedList<AuctionLot> lots = auctionLots.getAllQSorted();
        int idx = lots.binarySearch(new AuctionLot(id));
        return idx>=0 ? lots.get(idx) : null;
    }

    public AuctionLot findLot(String name){
        AuctionLot lot = new AuctionLot(name);
        int idx = auctionLots.find(lot);
        return idx>=0 ? auctionLots.getList(lot).get(idx) : null;
    }
}
