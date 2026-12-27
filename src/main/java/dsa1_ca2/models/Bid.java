package dsa1_ca2.models;

import java.time.LocalDateTime;

public class Bid implements Comparable<Bid>{
    private String bidder;
    private String lot;
    private double amount;
    private LocalDateTime dateTimePlaced;
    private boolean winner;

    // Constructors
    // basic constructor
    public Bid(Bidder bidder, AuctionLot lot, double amount, LocalDateTime dateTimePlaced){
        setBidder(bidder.getName());
        setLot(lot.getName());
        setAmount(amount);
        setDateTimePlaced(dateTimePlaced);
    }

    // for use instead of null for getHighestBid
    public Bid(){
        setBidder("");
        setLot("");
        setAmount(0);
        setDateTimePlaced(LocalDateTime.MIN);
    }

    // Getters & Setters
    public String getBidder() {
        return bidder;
    }

    public void setBidder(String bidder) {
        this.bidder = bidder;
    }
    public void setBidder(Bidder bidder){this.bidder=bidder.getName();}

    public String getLot(){return lot;}

    public void setLot(String lot){this.lot=lot;}
    public void setLot(AuctionLot lot){this.lot=lot.getName();}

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

    public boolean isWinner() {
        return winner;
    }

    public void setWinner(boolean winner) {
        this.winner = winner;
    }

    @Override
    public int compareTo(Bid o) {
        return Math.toIntExact(Math.round(this.amount - o.amount));
    }

    @Override
    public int hashCode(){
        return dateTimePlaced.getSecond();
    }

    @Override
    public boolean equals(Object o){
        if(!(o instanceof Bid)) return false;
        return this.bidder.equalsIgnoreCase(((Bid) o).bidder)&&this.lot.equalsIgnoreCase(((Bid) o).lot)&& Math.round(this.amount)==Math.round(((Bid) o).amount) &&this.dateTimePlaced==((Bid) o).dateTimePlaced;
    }
}
