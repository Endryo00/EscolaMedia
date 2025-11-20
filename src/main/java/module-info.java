module com.example.escolamedia {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.escolamedia to javafx.fxml;
    exports com.example.escolamedia;
}