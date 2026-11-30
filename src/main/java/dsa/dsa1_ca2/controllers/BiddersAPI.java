package dsa.dsa1_ca2.controllers;

import dsa.dsa1_ca2.models.Bidder;
import dsa.dsa1_ca2.utils.HashTable;
import dsa.dsa1_ca2.utils.LinkedList;

public class BiddersAPI {
    private HashTable<Bidder> bidders = new HashTable<>(10);
    private int nextBidderID=1;

    // Getters & Setters
    public int getNextBidderID(){
        return nextBidderID++;
    }

    public void decrementBidderID(){
        nextBidderID--;
    }

    public void setNextBidderID(){
        for(Bidder bidder : bidders.getAll()){
            if(bidder.getID()>=nextBidderID) nextBidderID=1+bidder.getID();
        }
    }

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

    public Bidder findBidder(int id){
        LinkedList<Bidder> list = bidders.getAllQSorted();
        int idx = list.binarySearch(new Bidder(id));
        return idx>=0 ? list.get(idx) : null;
    }

    public Bidder findBidder(String name){
        LinkedList<Bidder> list = bidders.getAllQSorted((a,b) -> a.getName().compareToIgnoreCase(b.getName()));
        int idx = list.binarySearch(((a,b)-> a.getName().compareToIgnoreCase(b.getName())), new Bidder(name));
        return idx>=0 ? list.get(idx) : null;
    }

    public void reset(){
        bidders = new HashTable<>(10);
        nextBidderID=1;
    }
}
