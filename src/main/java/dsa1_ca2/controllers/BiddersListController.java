package dsa1_ca2.controllers;

import dsa1_ca2.run.HelloApplication;
import dsa1_ca2.models.AuctionLot;
import dsa1_ca2.models.Bidder;
import dsa1_ca2.models.View;
import dsa1_ca2.utils.LinkedList;
import dsa1_ca2.utils.Utilities;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;

import java.util.Comparator;

import static dsa1_ca2.models.DataStorage.*;

public class BiddersListController extends Controller {
    // FXML Components
    // Add bidder form
    @FXML
    private TextField newBidderName;
    @FXML
    private TextField newBidderPhone;
    @FXML
    private TextField newBidderEmail;
    @FXML
    private TextField newBidderAddress;
    @FXML
    private Button bidderSubmitButton;

    // sorting
    @FXML
    private MenuButton bidderSortMenu;

    // tableview
    @FXML
    private TableView<Bidder> biddersTable;
    @FXML
    private TableColumn<Bidder, String> bidderNameColumn;
    @FXML
    private TableColumn<Bidder, String> bidderPhoneColumn;
    @FXML
    private TableColumn<Bidder, String> bidderEmailColumn;
    @FXML
    private TableColumn<Bidder, String> bidderAddressColumn;

    @Override
    public void initView() {
        view = new View(View.Page.BIDDER_LIST, null);
        clearForm(new ActionEvent());

        // set cell value factories
        bidderNameColumn.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getName()));
        bidderPhoneColumn.setCellValueFactory(d-> new SimpleStringProperty(d.getValue().getPhone()));
        bidderEmailColumn.setCellValueFactory(d-> new SimpleStringProperty(d.getValue().getEmail()));
        bidderAddressColumn.setCellValueFactory(d-> new SimpleStringProperty(d.getValue().getAddress()));

        // search
        LinkedList<Bidder> bidders = biddersAPI.getBiddersList();
        String term = searchBar.getText().trim();
        if(term!=null && !term.isBlank()){
            Bidder exact = biddersAPI.findBidder(term);
            bidders = biddersAPI.search(exact, bidders, term);
            if(exact!=null) bidders.prepend(exact);
        }

        Comparator<Bidder> c = bidders.size()>1 ? getBidderComparator() : null;

        // init table
        if(bidders!=null&&bidders.size()>0) biddersTable.setItems(bidders.quickSort(c, 0, bidders.size()-1).customListToObservable());
        else if (bidders!=null) biddersTable.setItems(bidders.customListToObservable());
        biddersTable.setPlaceholder(new Label(biddersAPI.getBidders().getItemCount()==0 ? "There are no bidders in the system" : "None of the bidders in the system match the search term"));
    }

    private Comparator<Bidder> getBidderComparator() {
        int order = isDescCB.isSelected() ? 1 : -1; // multiply in comparator to reverse order
        RadioMenuItem rmi = (RadioMenuItem) ((RadioMenuItem) bidderSortMenu.getItems().get(1)).getToggleGroup().getSelectedToggle();
        String sortBy = rmi!=null ? rmi.getText().toLowerCase() : null;
        Comparator<Bidder> c;
        switch (sortBy) {
            case "email" -> c=(a,b) -> a.getEmail().compareToIgnoreCase(b.getEmail())*order;
            case null, default -> c=(a,b)-> a.compareTo(b)*order;
        }
        return c;
    }

    // not used
    @Override
    public void initView(AuctionLot lot) {
        initView();
    }

    @Override
    public void initView(Bidder bidder) {
        initView();
    }

    public void addBidder(ActionEvent event){
        if(!verifyForm(event)) return;

        biddersAPI.addBidder(new Bidder(newBidderName.getText(), newBidderAddress.getText(), newBidderPhone.getText(), newBidderEmail.getText()));
        clearForm(event);
        initView();
    }

    public void selectBidder(MouseEvent event){
        Bidder b = biddersTable.getSelectionModel().getSelectedItem();
        if(b!=null){
            lastView=view;
            HelloApplication.switchView("bidder-details-view.fxml", b);
        }
    }

    public void refresh(Event e){
        //System.out.println(e.getSource());
        initView();
    }

    @Override
    public boolean verifyForm(ActionEvent event){
        LinkedList<String> errors = new LinkedList<>();
        if(newBidderName.getText()==null || newBidderName.getText().isBlank()) errors.add("Name");
        if(newBidderPhone.getText()==null || newBidderPhone.getText().isBlank() || !Utilities.isAllDigits(newBidderPhone.getText())) errors.add("Phone number");
        if(newBidderEmail.getText()==null || newBidderEmail.getText().isBlank() || !Utilities.isEmail(newBidderEmail.getText())) errors.add("Email address");
        if(newBidderAddress.getText()==null || newBidderEmail.getText().isBlank()) errors.add("Address");
        formSubmitWarning.setText("Form could not be submitted because the following fields are empty or invalid: " + errors.toString());
        formSubmitWarning.setVisible(errors.size()>0);
        return errors.size()==0;
    }

    @Override
    public void clearForm(ActionEvent event){
        newBidderName.clear();
        newBidderPhone.clear();
        newBidderEmail.clear();
        newBidderAddress.clear();
        formSubmitWarning.setVisible(false);
        formSubmitWarning.setText("Form could not be submitted because the following fields are empty or invalid: ");
    }
}
