package dsa1_ca2.controllers;

import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import dsa1_ca2.models.*;
import dsa1_ca2.run.HelloApplication;
import dsa1_ca2.utils.LinkedList;
import dsa1_ca2.utils.Utilities;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.input.InputEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Iterator;
import java.util.Optional;

import static dsa1_ca2.models.DataStorage.*;

public abstract class Controller {
    private final int MAX_NAME_LENGTH = 40;
    private final int MAX_DESCRIPTION_LENGTH = 150;
    private final int MAX_EMAIL_LENGTH = 25;
    View view;

    // FXML components
    // menu bar components (shared name across scenes)
    // file submenu
    @FXML
    MenuItem menuSave;
    @FXML
    MenuItem menuOpen;
    @FXML
    MenuItem menuReset;
    @FXML
    Menu menuBack;

    // view submenu
    @FXML
    MenuItem menuLots;
    @FXML
    MenuItem menuBidders;

    // search & sort
    @FXML
    TextField searchBar;
    @FXML
    CheckBox isDescCB;

    @FXML
    Label formSubmitWarning;

    public Controller(){}

    public void switchView(ActionEvent event) {
        Object source = event.getSource();
        String fileName = source == menuLots ? "lots-list-view.fxml" : source == menuBidders ? "bidders-list-view.fxml" : "";
        if(fileName.isBlank()) return;
        lastView=view;
        HelloApplication.switchView(fileName);
    }

    public void save(Event event) throws Exception {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Save current session data");
        dialog.setHeaderText("Enter the name of the file to save to");
        Optional<String> result = dialog.showAndWait();
        String path = result.orElse("");
        if(path.isBlank()){
            showAlert(Alert.AlertType.ERROR,"File I/O Error", "Session data could not be saved: path is blank", "");
        }

        try {
            XStream xStream = new XStream(new DomDriver());
            ObjectOutputStream out = xStream.createObjectOutputStream(new FileWriter(path));
            DataStorage data = new DataStorage();
            data.save();
            out.writeObject(data);
            out.close();
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "File I/O Error", "Session data could not be saved", e.toString());
        }
    }

    public void load(Event event) throws Exception {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Load session data");
        dialog.setHeaderText("Enter the name of the file to load from");
        Optional<String> result = dialog.showAndWait();
        String path = result.orElse("");
        if(path.isBlank()){
            showAlert(Alert.AlertType.ERROR, "File I/O Error", "Session data could not be loaded: path is blank", "");
        }

        Class<?>[] classes = new Class[] {AuctionLotsAPI.class, BiddersAPI.class, AuctionLot.class, Bidder.class, Bid.class, LinkedList.class, DataStorage.class};
        XStream xStream = new XStream(new DomDriver());
        XStream.setupDefaultSecurity(xStream);
        xStream.allowTypes(classes);

        try {
            ObjectInputStream in = xStream.createObjectInputStream(new FileReader(path));
            DataStorage data = (DataStorage) in.readObject();
            auctionLotsAPI = data.savedLots;
            biddersAPI = data.savedBidders;
            in.close();
            initView();
        } catch (Exception e){
            showAlert(Alert.AlertType.ERROR, "File I/O Error", "Session data could not be loaded", e.toString());
            throw new Exception(e);
        }
    }

    public void reset(Event event){
        DataStorage.reset();
        initView();
    }

    public void back(ActionEvent event){
        if(lastView==null) return;
        View tmp = lastView;
        lastView=view;

        switch(tmp.page){
            case LOT_LIST, BIDDER_LIST: {
                HelloApplication.switchView(tmp.path);
                break;
            }
            case LOT_DETAILS:
                HelloApplication.switchView(tmp.path, (AuctionLot) tmp.getData());
                break;
            case BIDDER_DETAILS:
                HelloApplication.switchView(tmp.path, (Bidder) tmp.getData());
                break;
        }
    }

    public abstract void initView();

    public abstract void initView(AuctionLot lot);

    public abstract void initView(Bidder bidder);

    public boolean verifyForm(ActionEvent event){
        VBox vbox = (VBox) ((Button) event.getSource()).getParent();
        boolean verified = true;
        ObservableList<Node> children = vbox.getChildren();
        Iterator<Node> it = children.iterator();
        while(verified&&it.hasNext()){
            Node child = it.next();
            if(child instanceof TextField){
                verified = !((TextField) child).getText().isEmpty() && (!child.getId().toLowerCase().contains("phone") || ((TextField) child).getText().length() == 10);
            }
        }
        return verified;
    }

    public void clearForm(ActionEvent event){
        VBox parent = (VBox) ((Button) event.getSource()).getParent();
        for (Node child : parent.getChildren()) {
            child.setDisable(false);
            if (child instanceof TextInputControl) {
                ((TextInputControl) child).clear();
            } else if (child instanceof MenuButton) {
                for (MenuItem menuItem : ((MenuButton) child).getItems()) {
                    if (((CustomMenuItem) menuItem).getContent() instanceof HBox){
                            HBox hBox = (HBox) ((CustomMenuItem) menuItem).getContent();
                            ((TextField) hBox.getChildren().getLast()).clear();
                            ((CheckBox) hBox.getChildren().getFirst()).setSelected(false);
                    } else {
                        ((CheckBox) (((CustomMenuItem) menuItem).getContent())).setSelected(false);
                    }
                }
            } else if (child instanceof Spinner) {
                ((Spinner) child).getValueFactory().setValue(0);
            } else if (child instanceof DatePicker){
                ((DatePicker) child).setValue(null);
            } else if (child instanceof CheckBox){
                ((CheckBox) child).setSelected(false);
            }
        }
    }

    public void verifyLength(InputEvent event) {
        TextInputControl source = (TextInputControl) event.getSource();
        switch (source.getId()) {
            case "newLotName", "newBidderName", "newName", "editName":
                if (source.getText().length() > MAX_NAME_LENGTH) source.deletePreviousChar();
                return;
            case "newLotDescription", "newDescription", "newBidderAddress", "editDesc", "editAddr":
                if (source.getText().length() > MAX_DESCRIPTION_LENGTH) source.deletePreviousChar();
                return;
            case "newBidderEmail", "editEmail":
                if(source.getText().length() > MAX_EMAIL_LENGTH) source.deletePreviousChar();
                return;
            case "newBidderPhone", "editPhone":
                if(source.getText().length() > 10) source.deletePreviousChar();

        }
    }

    public void verifyEmail(InputEvent event){
        TextField source = (TextField) event.getSource();
        boolean isEmail = Utilities.isEmail(source.getText());
        if(!isEmail) formSubmitWarning.setText("Email address must be valid!");
        formSubmitWarning.setVisible(!isEmail);
    }

    public void verifyPhone(InputEvent event) {
        TextInputControl source = (TextInputControl) event.getSource();
        verifyLength(event);
        if (!(Character.isDigit(source.getText().charAt(source.getLength()-1)))) {
            source.deletePreviousChar();
        }
    }

    boolean verifyTextInput(TextInputControl tic){
        return !(tic.getText()==null || tic.getText().isBlank()) && (!(tic.getId() != null && tic.getId().toLowerCase().contains("phone")) || tic.getText().length() == 10);
    }

    public void showAlert(Alert.AlertType type, String title, String header, String content){
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(header);
        if(!content.isBlank()) alert.setContentText(content);
        alert.show();
    }
}
