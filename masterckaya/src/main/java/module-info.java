module com.example.masterckaya {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires jdk.javadoc;
    requires java.desktop;


    opens com.example.masterckaya to javafx.fxml;
    exports com.example.masterckaya;
}