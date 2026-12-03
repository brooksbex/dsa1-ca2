package dsa.dsa1_ca2.models;

public class View {
    public enum Page{
        LOT_LIST,
        BIDDER_LIST,
        LOT_DETAILS,
        BIDDER_DETAILS
    }
    public Page page;
    public String path;
    private AuctionLot lot;
    private Bidder bidder;

    public View(Page page, Object o){
        this.page=page;
        switch(page){
            case LOT_LIST:
                path="lots-list-view.fxml";
            case BIDDER_LIST:
                path="bidders-list-view.fxml";
            case LOT_DETAILS:
                path="lot-details-view.fxml";
                lot=(AuctionLot) o;
            case BIDDER_DETAILS:
                path="bidder-details-view.fxml";
                bidder=(Bidder) o;
        }
    }

    public Object getData(){
        switch(page){
            case LOT_DETAILS:
                return lot;
            case BIDDER_DETAILS:
                return bidder;
            default:
                return null;
        }
    }
}
