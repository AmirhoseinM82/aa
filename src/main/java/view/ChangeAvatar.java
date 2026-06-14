package view;

import controller.Controller;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import model.App;
import model.Avatar;

import java.io.File;
import java.io.FileInputStream;
import java.net.URL;

public class ChangeAvatar extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        URL url = ChangeAvatar.class.getResource("/FXML/ChangeAvatar.fxml");
        BorderPane borderPane = FXMLLoader.load(url);


        Button button = new Button("Select another avatar");
        button.setOnAction(value ->  {
            try {
                FileChooser fileChooser = new FileChooser();
                fileChooser.setTitle("Search Image");
                fileChooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("Search image", "*.png", "*.jpg"));
                File selectedFile = fileChooser.showOpenDialog(stage);

                if (selectedFile != null) {
                    App.getCurrentUser().setAvatarPath(selectedFile.toString());
                }
            } catch (Exception e) {
                System.out.println("You must handle the error: " + e.getMessage());
            }
        });


        borderPane.setLeft(button);

        Scene scene = new Scene(borderPane);
        Controller.themeCheck(scene);
        stage.setScene(scene);
        stage.show();
    }

    public void Back(MouseEvent mouseEvent) throws Exception {
        new ProfileMenu().start(RegisterLoginMenu.stage);
    }

    public void Avatar1(MouseEvent mouseEvent) throws Exception {
        App.getCurrentUser().setAvatarPath(Avatar.class.getResource("/IMAGES/Man 01.jpg").toExternalForm());
        new ProfileMenu().start(RegisterLoginMenu.stage);
    }

    public void Avatar2(MouseEvent mouseEvent) throws Exception {
        App.getCurrentUser().setAvatarPath(Avatar.class.getResource("/IMAGES/Man 02.jpg").toExternalForm());
        new ProfileMenu().start(RegisterLoginMenu.stage);
    }

    public void Avatar3(MouseEvent mouseEvent) throws Exception {
        App.getCurrentUser().setAvatarPath(Avatar.class.getResource("/IMAGES/Man 03.jpg").toExternalForm());
        new ProfileMenu().start(RegisterLoginMenu.stage);
    }

    public void Avatar4(MouseEvent mouseEvent) throws Exception {
        App.getCurrentUser().setAvatarPath(Avatar.class.getResource("/IMAGES/Man 04.jpg").toExternalForm());
        new ProfileMenu().start(RegisterLoginMenu.stage);
    }
}
