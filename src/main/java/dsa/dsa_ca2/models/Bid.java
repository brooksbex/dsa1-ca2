package dsa.dsa_ca2.models;

import java.time.LocalDateTime;

public class Bid implements Comparable<Bid>{
    private int id;
    private int bidderID;
    private int lotID;
    private double amount;
    private LocalDateTime dateTimePlaced;

    // Constructors
    // basic constructor
    public Bid(int bidderID, int lotID, double amount, LocalDateTime dateTimePlaced){
        setID();
        setBidderID(bidderID);
        setLotID(lotID);
        setAmount(amount);
        setDateTimePlaced(dateTimePlaced);
    }

    // Getters & Setters
    public int getID() {
        return id;
    }

    public void setID() {
        id = DataStorage.auctionLotsAPI.getNextBidID();
    }

    public int getBidderID() {
        return bidderID;
    }

    public void setBidderID(int bidderID) {
        this.bidderID = bidderID;
    }

    public int getLotID(){return lotID;}

    public void setLotID(int lotID){this.lotID=lotID;}

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount>=0 ? amount : this.amount;
    }

    public LocalDateTime getDateTimePlaced() {
        return dateTimePlaced;
    }

    public void setDateTimePlaced(LocalDateTime dateTimePlaced) {
        this.dateTimePlaced = dateTimePlaced;
    }

    @Override
    public int compareTo(Bid o) {
        return this.id-o.id;
    }

    @Override
    public int hashCode(){
        return id % 10;
    }

    @Override
    public boolean equals(Object obj){
        if(!(obj instanceof Bid)) return false;
        return this.id==((Bid) obj).id;
    }
}
