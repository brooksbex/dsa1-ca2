package dsa1_ca2.models;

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
                break;
            case BIDDER_LIST:
                path="bidders-list-view.fxml";
                break;
            case LOT_DETAILS:
                path="lot-details-view.fxml";
                lot=(AuctionLot) o;
                break;
            case BIDDER_DETAILS:
                path="bidder-details-view.fxml";
                bidder=(Bidder) o;
                break;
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
