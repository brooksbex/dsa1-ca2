package dsa.dsa1_ca2.models;

public class Bidder implements Comparable<Bidder>{
    private String name;
    private String address;
    private String phone;
    private String email;

    // Constructors
    // basic constructor
    public Bidder(String name, String address, String phone, String email){
        setName(name);
        setAddress(address);
        setPhone(phone);
        setEmail(email);
    }

    // search constructors

    public Bidder(String name){
        setName(name);
    }

    // Getters & Setters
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

    public boolean partialMatch(String s){
        return name.toLowerCase().contains(s.toLowerCase()) || email.toLowerCase().contains(s.toLowerCase()) || address.toLowerCase().contains(s.toLowerCase());
    }

    @Override
    public int compareTo(Bidder o) {
        return this.name.compareTo(o.name);
    }

    @Override
    public int hashCode(){
        int sum = 0;
        for(int i=0; i<name.length()/2;i++){
            sum+=name.toLowerCase().charAt(i);
        }
        return sum;
    }

    // means binary search in LinkedList does not allow partial match
    @Override
    public boolean equals(Object obj){
        if(!(obj instanceof Bidder)) return false;
        return this.name.equalsIgnoreCase((((Bidder) obj).name));
    }

    @Override
    public String toString(){
        return name;
    }
}
