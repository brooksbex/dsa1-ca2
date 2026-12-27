package dsa1_ca2.controllers;

import dsa1_ca2.models.AuctionLot;
import dsa1_ca2.models.Bid;
import dsa1_ca2.utils.HashTable;
import dsa1_ca2.utils.LinkedList;
import dsa1_ca2.utils.Utilities;

import java.time.LocalDate;

public class AuctionLotsAPI {
    private HashTable<AuctionLot> auctionLots = new HashTable<>(10);
    private LinkedList<String> lotTypes = new LinkedList<>();

    // Constructor
    public AuctionLotsAPI(){
        defaultLotTypes();
    }

    public AuctionLotsAPI(LinkedList<String> lotTypes){
        setLotTypes(lotTypes);
    }

    // Getters & Setters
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

    public void defaultLotTypes(){
        lotTypes = new LinkedList<String>().add("Furniture").add("Ceramics").add("Upholstery").add("Media").add("Electronics").add("Housewares").add("Clothing").add("Linens").add("Jewelry").add("Toys").add("Shoes").add("Stationery").add("Misc");
        lotTypes.quickSort(0, lotTypes.size()-1);
    }

    public LinkedList<Bid> getAllBids(){
        LinkedList<Bid> bids = new LinkedList<>();
            for (AuctionLot lot : auctionLots.getAll()) {
                bids.add(lot.getBidsList());
            }
        return bids;
    }

    // returns list of bids associated with a specific bidder
    public LinkedList<Bid> getBids(String bidder){
        LinkedList<Bid> bids = new LinkedList<>();
        for(Bid bid : getAllBids()){
            if(bidder.equalsIgnoreCase(bid.getBidder())) bids.add(bid);
        }
        return bids;
    }

    public void reset(){
        auctionLots=new HashTable<>(10);
        // TO DO -- ADD MORE DEFAULT LOT TYPES
        defaultLotTypes();
    }

    public void addLot(AuctionLot lot){
        auctionLots.add(lot);
    }

    public AuctionLot removeLot(AuctionLot lot){return auctionLots.remove(lot);}

    // exact matches only, uses binary search
    public AuctionLot findLot(String name){
        AuctionLot lot = new AuctionLot(name);
        int idx = auctionLots.binarySearch(lot);
        return idx>=0 ? auctionLots.getList(lot).get(idx) : null;
    }

    // partial matches in name, type, & description (req. linear search)
    // searches full dataset
    public LinkedList<AuctionLot> search(LinkedList<AuctionLot> exclude, String term){
        return search(exclude, auctionLots.getAll(), term);
    }

    // searches a sublist (e.g., a filtered list)
    // intended to be used in tandem w/ binary search so you could insert the exact match at the head & not have it duplicated in the partial matches
    public LinkedList<AuctionLot> search(LinkedList<AuctionLot> exclude, LinkedList<AuctionLot> list, String term){
        term = term.toLowerCase();
        LinkedList<AuctionLot> lots = new LinkedList<>();
        for(AuctionLot lot : list){
            if(lot.partialMatch(term) && !exclude.contains(lot)) lots.add(lot);
        }
        return lots;
    }

    public LinkedList<AuctionLot> search(AuctionLot exclude, LinkedList<AuctionLot> list, String term){
        term = term.toLowerCase();
        LinkedList<AuctionLot> lots = new LinkedList<>();
        for(AuctionLot lot : list){
            if(lot.partialMatch(term) && !lot.equals(exclude)) lots.add(lot);
        }
        return lots;
    }

    // filters all auction lots
    public LinkedList<AuctionLot> filterLots(LinkedList<String> types, double minBid, double maxBid, double minAskingPrice, double maxAskingPrice, LocalDate minDoO, LocalDate maxDoO, boolean sold, boolean unsold){
        return filterLots(auctionLots.getAll(), types, minBid, maxBid, minAskingPrice, maxAskingPrice, minDoO, maxDoO, sold, unsold);
    }

    // filters a select list of auction lots
    public LinkedList<AuctionLot> filterLots(LinkedList<AuctionLot> auctionLots, LinkedList<String> types, double minBid, double maxBid, double minAskingPrice, double maxAskingPrice, LocalDate minDoO, LocalDate maxDoO, boolean sold, boolean unsold){
        LinkedList<AuctionLot> lots = new LinkedList<>();
        for(AuctionLot lot : auctionLots){
            if(lot.matchFilter(types, minBid, maxBid, minAskingPrice, maxAskingPrice, minDoO, maxDoO, sold, unsold)) lots.add(lot);
        }
        return lots;
    }

    // TO DO: ADD SORT METHODS (?) or handle directly in controller?
}
