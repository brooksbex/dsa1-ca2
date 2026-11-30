package dsa.dsa1_ca2.models;

public class Bidder implements Comparable<Bidder>{
    private int id;
    private String name;
    private String address;
    private String phone;
    private String email;

    // Constructors
    // basic constructor
    public Bidder(String name, String address, String phone, String email){
        setID();
        setName(name);
        setAddress(address);
        setPhone(phone);
        setEmail(email);
    }

    // search constructors
    public Bidder(int id){
        this.id=id;
    }

    public Bidder(String name){
        setName(name);
    }

    // Getters & Setters
    public int getID() {
        return id;
    }

    public void setID() {
        id = DataStorage.biddersAPI.getNextBidderID();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public int compareTo(Bidder o) {
        return this.id-o.id;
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
    public boolean equals(Object obj){
        if(!(obj instanceof Bidder)) return false;
        return this.id==((Bidder) obj).id || this.name.toLowerCase().contains((((Bidder) obj).name).toLowerCase());
    }
}
