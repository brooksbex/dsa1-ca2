package dsa1_ca2.controllers;

import dsa1_ca2.run.HelloApplication;
import dsa1_ca2.models.AuctionLot;
import dsa1_ca2.models.Bidder;
import dsa1_ca2.models.DataStorage;
import dsa1_ca2.models.View;
import dsa1_ca2.utils.LinkedList;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.FillRule;
import javafx.scene.shape.SVGPath;
import javafx.scene.text.Font;
import org.controlsfx.control.RangeSlider;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Comparator;

import static dsa1_ca2.models.DataStorage.auctionLotsAPI;

public class LotsListController extends Controller {
    // FXML Components
    // New Lot Form
    @FXML
    private TextField newLotName;
    @FXML
    private TextField newLotImgURL;
    @FXML
    private ChoiceBox<String> newLotType;
    @FXML
    private DatePicker newLotDateOfOrigin;
    @FXML
    private Spinner<Double> newLotPrice;
    @FXML
    private TextArea newLotDescription;
    @FXML
    private Button lotSubmitButton;

    // Filter
    @FXML
    private Menu typeFilterMenu;
    @FXML
    private DatePicker minDateFilter;
    @FXML
    private DatePicker maxDateFilter;
    @FXML
    private CheckBox soldFilterCB;
    @FXML
    private CheckBox unsoldFilterCB;
    @FXML
    private HBox bidRangeFilterBox;
    private RangeSlider bidRangeSliderFilter;
    @FXML
    private HBox askingPriceFilterBox;
    private RangeSlider askingPriceSliderFilter;

    // Sort
    @FXML
    private MenuButton lotSortMenu;

    // Lots table
    @FXML
    private TableView<AuctionLot> lotsTable;
    @FXML
    private TableColumn<AuctionLot, SVGPath> lotStatusColumn; // indicates whether lot is sold or unsold
    @FXML
    private TableColumn<AuctionLot, ImageView> lotImgColumn; // NOTE: IMAGES NEED FIXING
    @FXML
    private TableColumn<AuctionLot, String> lotNameColumn;
    @FXML
    private TableColumn<AuctionLot, String> lotTypeColumn;
    @FXML
    private TableColumn<AuctionLot, Integer> lotYearColumn;
    @FXML
    private TableColumn<AuctionLot, Double> lotGuidePriceColumn;
    @FXML
    private TableColumn<AuctionLot, Double> lotBidColumn; // displays current highest bid for a lot or 0 if no bids

    @Override
    public void initView() {
        view = new View(View.Page.LOT_LIST, null);
        clearForm(new ActionEvent());

        // init spinner(s)
        newLotPrice.setValueFactory(new SpinnerValueFactory.DoubleSpinnerValueFactory(0.0, 999999.99, 0, 50));
        newLotPrice.setEditable(true);

        // avoid adding duplicates but don't destroy & recreate to avoid clearing filter selections on re-initializing view
        LinkedList<String> types = new LinkedList<>();
        for(MenuItem mi : typeFilterMenu.getItems()){
            types.add(((CheckBox) ((CustomMenuItem) mi).getContent()).getText());
        }
        for(String type : auctionLotsAPI.getLotTypes()){
            if(!types.contains(type)){
                CheckBox cb = new CheckBox(type);
                cb.setTextFill(Color.rgb(0,0,0));
                CustomMenuItem cmi = new CustomMenuItem(cb);
                cmi.setHideOnClick(false);
                cmi.setOnAction(this::refresh);
                typeFilterMenu.getItems().add(cmi);
                auctionLotsAPI.addLotType(type);
            }
        }

        newLotType.setItems(auctionLotsAPI.getLotTypes().customListToObservable());

        // init range slider filters if necessary
        // to-do: fix how they look idk
        bidRangeSliderFilter= bidRangeSliderFilter==null ? new RangeSlider(0.0d, 99999.99d, 0.0d, 999999.99d) : bidRangeSliderFilter;
        if(!bidRangeFilterBox.getChildren().contains(bidRangeSliderFilter)) bidRangeFilterBox.getChildren().add(bidRangeSliderFilter);
        bidRangeSliderFilter.setOnMouseReleased(this::refresh);
        bidRangeSliderFilter.setShowTickMarks(true);
        bidRangeSliderFilter.setShowTickLabels(true);
        bidRangeSliderFilter.setMajorTickUnit(5000.0d);

        askingPriceSliderFilter= askingPriceSliderFilter==null ? new RangeSlider(0.0d, 99999.99d, 0.0d, 999999.99d) : askingPriceSliderFilter;
        if(!askingPriceFilterBox.getChildren().contains(askingPriceSliderFilter)) askingPriceFilterBox.getChildren().add(askingPriceSliderFilter);
        askingPriceSliderFilter.setOnMouseReleased(this::refresh);
        askingPriceSliderFilter.setShowTickMarks(true);
        askingPriceSliderFilter.setShowTickLabels(true);
        askingPriceSliderFilter.setMajorTickUnit(5000.0d);

        initTable(types);
    }

    // doesnt work and idk why because it should be passing by reference
//    private void initRangeSlider(HBox parent, RangeSlider slider, double min, double max, double low, double high, double majorTickUnit){
//        slider = slider==null ? new RangeSlider(min, max, low, high) : slider;
//        if(!parent.getChildren().contains(slider)) parent.getChildren().add(slider);
//        slider.setOnMouseReleased(this::refresh);
//        slider.setShowTickMarks(true);
//        slider.setShowTickLabels(true);
//        slider.setMajorTickUnit(majorTickUnit);
//    }

    private void initTable(LinkedList<String> types){
        // init table columns
        lotStatusColumn.setCellValueFactory(d -> {
            SVGPath yes = new SVGPath();
            yes.setContent("M22 12C22 17.5228 17.5228 22 12 22C6.47715 22 2 17.5228 2 12C2 6.47715 6.47715 2 12 2C17.5228 2 22 6.47715 22 12ZM16.0303 8.96967C16.3232 9.26256 16.3232 9.73744 16.0303 10.0303L11.0303 15.0303C10.7374 15.3232 10.2626 15.3232 9.96967 15.0303L7.96967 13.0303C7.67678 12.7374 7.67678 12.2626 7.96967 11.9697C8.26256 11.6768 8.73744 11.6768 9.03033 11.9697L10.5 13.4393L12.7348 11.2045L14.9697 8.96967C15.2626 8.67678 15.7374 8.67678 16.0303 8.96967Z");
            yes.setFillRule(FillRule.EVEN_ODD);
            SVGPath no = new SVGPath();
            no.setContent("M12.12 10l3.53 3.53-2.12 2.12L10 12.12l-3.54 3.54-2.12-2.12L7.88 10 4.34 6.46l2.12-2.12L10 7.88l3.54-3.53 2.12 2.12z");
            return new SimpleObjectProperty<>(d.getValue().isSold() ? yes : no);
        });
        // TO-DO: MAKE IMAGES FUCKING WORK & SET THE IMAGE COLUMN CELL VALUE FACTORY
        lotImgColumn.setCellValueFactory(d -> new SimpleObjectProperty<>(new ImageView(new Image(d.getValue().getImageURL(), 50.0, 50.0, true, true))));
        lotNameColumn.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getName()));
        lotTypeColumn.setCellValueFactory(d-> new SimpleStringProperty(d.getValue().getType()));
        lotYearColumn.setCellValueFactory(d -> new SimpleObjectProperty<>(d.getValue().getDateOfOrigin().getYear()));
        lotGuidePriceColumn.setCellValueFactory(d-> new SimpleObjectProperty<>(d.getValue().getAskingPrice()));
        lotBidColumn.setCellValueFactory(d -> new SimpleObjectProperty<>(d.getValue().getBidsList().size() > 0 ? d.getValue().getHighestBid().getAmount() : 0));

        // get types to filter by
        types = new LinkedList<>();
        for(MenuItem mi : typeFilterMenu.getItems()){
            CheckBox cb = (CheckBox) ((CustomMenuItem) mi).getContent();
            if(cb.isSelected()) types.add(cb.getText());
        }

        // handle filter & search (filter first then search)
        LinkedList<AuctionLot> lots = auctionLotsAPI.filterLots(types.size()>0 ? types : auctionLotsAPI.getLotTypes(), bidRangeSliderFilter.getLowValue(), bidRangeSliderFilter.getHighValue(), askingPriceSliderFilter.getLowValue(), askingPriceSliderFilter.getHighValue(), minDateFilter.getValue()!=null ? minDateFilter.getValue() : LocalDate.MIN, maxDateFilter.getValue()!=null ? maxDateFilter.getValue() : LocalDate.MAX, soldFilterCB.isSelected(), unsoldFilterCB.isSelected());
        String term = searchBar.getText().trim();
        if(term!=null && !term.isBlank()){
            AuctionLot exact = auctionLotsAPI.findLot(term);
            lots = auctionLotsAPI.search(exact, lots, term);
            if(exact!=null) lots.prepend(exact);
        }

        Comparator<AuctionLot> c = lots.size()>1 ? getAuctionLotComparator() : null;

        // init table
        if(lots!=null && lots.size()>1) lotsTable.setItems(lots.quickSort(c, 0, lots.size()-1).customListToObservable());
        else if (lots!=null) lotsTable.setItems(lots.customListToObservable());
        lotsTable.setPlaceholder(new Label(auctionLotsAPI.getAuctionLots().getItemCount()==0 ? "There are no lots in the system." : "No lots in the system match your search term and filter conditions."));

    }

    public void refresh(Event e){
        //System.out.println(e.getSource());
        initView();
    }

    private Comparator<AuctionLot> getAuctionLotComparator() {
        int order = isDescCB.isSelected() ? 1 : -1; // multiply in comparator to reverse order
        RadioMenuItem rmi = ((RadioMenuItem) ((RadioMenuItem) lotSortMenu.getItems().get(1)).getToggleGroup().getSelectedToggle());
        String sortBy = rmi != null ? rmi.getText().toLowerCase() : null;
        Comparator<AuctionLot> c;
        switch (sortBy){
            case "year" -> c = (a,b) -> (a.getDateOfOrigin().getYear()-b.getDateOfOrigin().getYear())*order;
            case "type" -> c = (a,b) -> a.getType().compareToIgnoreCase(b.getType())*order;
            case "highest bid" -> c = (a, b) -> Math.toIntExact((long) (a.getHighestBid().getAmount() - b.getHighestBid().getAmount())) * order;
            case "asking price" -> c = (a,b) -> Math.toIntExact((long) (a.getAskingPrice()-b.getAskingPrice()))*order;
            case null, default -> c = (a,b) -> a.compareTo(b)*order;
        }
        return c;
    }

    // not used
    @Override
    public void initView(AuctionLot lot) {
        initView();
    }

    // not used
    @Override
    public void initView(Bidder bidder) {
        initView();
    }

    @Override
    public void clearForm(ActionEvent event){
        newLotName.clear();
        newLotImgURL.clear();
        newLotType.setValue("Select Lot Type");
        newLotDateOfOrigin.setValue(null);
        if(newLotPrice.getValueFactory()!=null) newLotPrice.getValueFactory().setValue(0.0d);
        newLotDescription.clear();
        formSubmitWarning.setVisible(false);
        formSubmitWarning.setText("Form could not be submitted because the following fields are empty or invalid: ");
    }

    @Override
    public boolean verifyForm(ActionEvent event){
        LinkedList<String> errors = new LinkedList<>();
        if(newLotName.getText()==null || newLotName.getText().isBlank()) errors.add("Name");
        if(newLotImgURL.getText()==null || newLotImgURL.getText().isBlank()) errors.add("Image URL");
        if(newLotType.getValue()==null || newLotType.getValue().equalsIgnoreCase("select lot type")) errors.add("Type");
        if(newLotDateOfOrigin.getValue()==null || LocalDate.now().isBefore(newLotDateOfOrigin.getValue())) errors.add("Date of Origin");
        if(newLotDescription.getText()==null || newLotDescription.getText().isBlank()) errors.add("Description");
        formSubmitWarning.setText("Form could not be submitted because the following fields are empty or invalid: " + errors.toString());
        formSubmitWarning.setVisible(errors.size()>0);
        return errors.size()==0;
    }

    public void addLot(ActionEvent event){
        if(!verifyForm(event)) return;

        auctionLotsAPI.addLot(new AuctionLot(newLotName.getText().trim(), newLotDescription.getText().trim(), newLotType.getValue(), newLotImgURL.getText().trim(), newLotDateOfOrigin.getValue(), newLotPrice.getValue()));
        clearForm(event);
        initView();
    }

    public void selectLot(MouseEvent event){
        AuctionLot lot = lotsTable.getSelectionModel().getSelectedItem();
        if(lot!=null) {
            DataStorage.lastView=view;
            HelloApplication.switchView("lot-details-view.fxml", lot);
        }
    }
}
