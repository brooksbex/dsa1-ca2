package dsa1_ca2.models;

import dsa1_ca2.utils.HashTable;
import dsa1_ca2.utils.LinkedList;
import dsa1_ca2.utils.Utilities;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Comparator;

public class AuctionLot implements Comparable<AuctionLot> {
    private String name;
    private String description;
    private String type;
    private String imageURL;
    private LocalDate dateOfOrigin;
    private boolean sold=false;
    private double askingPrice=0.0d;
    private double finalPrice=0.0d;
    private LocalDateTime dateTimeOfSale;
    private HashTable<Bid> bids;

    // Constructors
    // basic constructor
    public AuctionLot(String name, String description, String type, String imageURL, LocalDate dateOfOrigin, double askingPrice){
        setName(name);
        setDescription(description);
        setType(type);
        setImageURL(imageURL);
        setDateOfOrigin(dateOfOrigin);
        setAskingPrice(askingPrice);
        bids = new HashTable<>(10);
    }

    // search constructors
    public AuctionLot(String name){
        setName(name);
        bids=new HashTable<>(10);
    }

    // Getters & Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getImageURL() {
        return imageURL;
    }

    public void setImageURL(String imageURL) {
        this.imageURL = imageURL.substring(0, 5).equalsIgnoreCase("file:/") ? imageURL.replace("\\", "/") : "file:/"+imageURL.replace("\\", "/");
    }

    public LocalDate getDateOfOrigin() {
        return dateOfOrigin;
    }

    public void setDateOfOrigin(LocalDate dateOfOrigin) {
        this.dateOfOrigin = dateOfOrigin;
    }

    public boolean isSold() {
        return sold;
    }

    public void setSold(boolean sold) {
        this.sold = sold;
    }

    public double getAskingPrice() {
        return askingPrice;
    }

    public void setAskingPrice(double askingPrice) {
        this.askingPrice = askingPrice>=0.0d ? askingPrice : this.askingPrice;
    }

    public double getFinalPrice() {
        return finalPrice;
    }

    public void setFinalPrice(double finalPrice) {
        this.finalPrice = finalPrice>=0.0d ? finalPrice : this.finalPrice;
    }

    public LocalDateTime getDateTimeOfSale() {
        return dateTimeOfSale;
    }

    public void setDateTimeOfSale(LocalDateTime dateTimeOfSale) {
        this.dateTimeOfSale = dateTimeOfSale;
    }

    public HashTable<Bid> getBids() {
        return bids;
    }

    public LinkedList<Bid> getBidsList(){return bids.getAll();}

    public LinkedList<Bid> getBidsList(Comparator<Bid> c){return bids.getItemCount()!=0 ? bids.getAllQSorted(c) : new LinkedList<>();}

    public void sortBidsDefault(){bids.quickSort(Comparable::compareTo);}

    public Bid getHighestBid(){
        if(bids.getItemCount()==0) return new Bid();
        Bid bid = bids.getAllQSorted((a,b) -> Math.toIntExact(Math.round(a.getAmount() - b.getAmount()))*-1).getFirst();
        return bid==null ? new Bid() : bid;
    }

    public void setBids(HashTable<Bid> bids) {
        this.bids = bids;
    }

    public int addBid(Bid bid){
        return bids.prepend(bid);
    }

    public boolean matchFilter(LinkedList<String> types, double minBid, double maxBid, double minAskingPrice, double maxAskingPrice, LocalDate minDoO, LocalDate maxDoO, boolean sold, boolean unsold){
        Bid b = getHighestBid();
        if(!sold && !unsold){
            sold=unsold=true;
        }
        return types.contains(type) &&
                (b == null || Utilities.validRange(b.getAmount(), minBid, maxBid)) &&
                Utilities.validRange(askingPrice, minAskingPrice, maxAskingPrice) &&
                ((dateOfOrigin.isAfter(minDoO) && dateOfOrigin.isBefore(maxDoO)) || (dateOfOrigin.isEqual(minDoO)||dateOfOrigin.isEqual(maxDoO))) &&
                (this.sold==sold||this.sold!=unsold);
    }

    @Override
    public int hashCode(){
        int sum = 0;
        for(int i=0; i<name.length()/2;i++){
            sum+=name.toLowerCase().charAt(i);
        }
        return sum;
    }

    @Override
    public int compareTo(AuctionLot o) {
        return this.name.compareTo(o.name);
    }

    // means binary search method in LinkedList does not allow partial matches
    @Override
    public boolean equals(Object obj){
        if(obj==null) return false;
        if(!(obj instanceof AuctionLot)) return false;

        return this.name.equalsIgnoreCase((((AuctionLot) obj).name));
    }

    public boolean partialMatch(String str){
        return name.toLowerCase().contains(str.toLowerCase()) || type.toLowerCase().contains(str.toLowerCase()) || description.toLowerCase().contains(str.toLowerCase());
    }

    @Override
    public String toString(){
        Bid bid = getHighestBid();
        return String.format("Name: %s | Type: %s | Highest Bid: %.2f", name, type, bid==null ? 0.0d : bid.getAmount());
    }
}
