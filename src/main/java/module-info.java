module com.example {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;
    requires com.google.gson;

    opens app to javafx.fxml;
    exports app;
}