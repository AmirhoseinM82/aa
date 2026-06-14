package view;

import controller.Controller;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import model.App;

import java.io.File;
import java.io.IOException;
import java.net.URL;

public class RegisterLoginMenu extends Application {

    public static Stage stage;
    public static void main(String[] args) throws IOException {
        //Controller.emptyUserJSOn();
        Controller.initializeUsers();
        launch();
        Controller.saveUsersInJSON();
    }

    @Override
    public void start(Stage stage) throws Exception {
        RegisterLoginMenu.stage = stage;
        URL url = RegisterLoginMenu.class.getResource("/FXML/RegisterLoginMenu.fxml");
        BorderPane borderPane = FXMLLoader.load(url);
        Scene scene = new Scene(borderPane);
        Controller.themeCheck(scene);
        stage.setScene(scene);
        stage.show();
    }


}