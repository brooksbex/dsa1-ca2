module dsa1_ca2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires xstream;

    opens dsa1_ca2 to javafx.fxml, xstream;
    exports dsa1_ca2;
    exports dsa1_ca2.run;
    opens dsa1_ca2.run to javafx.fxml;
    opens dsa1_ca2.models to xstream, javafx.fxml;
    opens dsa1_ca2.controllers to xstream, javafx.fxml;
    opens dsa1_ca2.utils to xstream;
}