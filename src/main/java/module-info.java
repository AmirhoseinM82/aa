module aa {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.google.gson;
    requires javafx.media;


    exports view;
    opens view to javafx.fxml,com.google.gson,javafx.media;
    exports model;
    opens model to com.google.gson;
}