module org.mayor.bank {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires java.sql;

    opens org.mayor.bank to javafx.fxml;
    exports org.mayor.bank;
}