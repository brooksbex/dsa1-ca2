module dsa.dsa1_ca2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires xstream;

    opens dsa.dsa1_ca2 to javafx.fxml;
    exports dsa.dsa1_ca2;
}