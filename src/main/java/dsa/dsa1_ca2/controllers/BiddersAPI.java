package dsa.dsa1_ca2.controllers;

import dsa.dsa1_ca2.models.Bidder;
import dsa.dsa1_ca2.models.Bidder;
import dsa.dsa1_ca2.utils.HashTable;
import dsa.dsa1_ca2.utils.LinkedList;

public class BiddersAPI {
    private HashTable<Bidder> bidders = new HashTable<>(10);

    // Getters & Setters
    public HashTable<Bidder> getBidders() {
        return bidders;
    }

    public LinkedList<Bidder> getBiddersList(){return bidders.getAll();}

    public void setBidders(HashTable<Bidder> bidders) {
        this.bidders = bidders;
    }

    public void addBidder(Bidder bidder){
        bidders.add(bidder);
    }

    public Bidder removeBidder(Bidder bidder){return bidders.remove(bidder);}

    // binary search, exact match only
    public Bidder findBidder(String name){
        Bidder b = new Bidder(name);
        int idx = bidders.binarySearch(b);
        return idx>=0 ? bidders.getList(b).get(idx) : null;
    }

    // partial matches in name, type, & description (req. linear search)
    // searches full dataset
    public LinkedList<Bidder> search(LinkedList<Bidder> exclude, String term){
        return search(exclude, bidders.getAll(), term);
    }

    // searches a sublist (e.g., a filtered list)
    // intended to be used in tandem w/ binary search so you could insert the exact match at the head & not have it duplicated in the partial matches
    public LinkedList<Bidder> search(LinkedList<Bidder> exclude, LinkedList<Bidder> list, String term){
        term = term.toLowerCase();
        LinkedList<Bidder> matches = new LinkedList<>();
        for(Bidder b : list){
            if(b.partialMatch(term) && !exclude.contains(b)) matches.add(b);
        }
        return matches;
    }

    public LinkedList<Bidder> search(Bidder exclude, LinkedList<Bidder> list, String term){
        term = term.toLowerCase();
        LinkedList<Bidder> matches = new LinkedList<>();
        for(Bidder b : list){
            if(b.partialMatch(term) && !b.equals(exclude)) matches.add(b);
        }
        return matches;
    }

    public void reset(){
        bidders = new HashTable<>(10);
    }
}
