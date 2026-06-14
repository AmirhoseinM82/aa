package view;

import controller.Controller;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import model.App;
import model.Avatar;

import java.net.URL;

public class ProfileMenu extends Application {

    public PasswordField password;
    public TextField username;
    @Override
    public void start(Stage stage) throws Exception {
        URL url = ProfileMenu.class.getResource("/FXML/ProfileMenu.fxml");
        BorderPane borderPane = FXMLLoader.load(url);

        Avatar avatar = new Avatar(App.getCurrentUser().getAvatarPath());
        borderPane.setTop(avatar);
        BorderPane.setAlignment(avatar,Pos.CENTER);

        Scene scene = new Scene(borderPane);
        Controller.themeCheck(scene);
        stage.setScene(scene);
        stage.show();
    }

    public void changeUsernamePassword(MouseEvent mouseEvent) throws Exception {
        if(username.getText().length() < 4){
            Controller.error("ProfileMenu error","username length is less than 4");
        }else if(App.getUserByUsername(username.getText()) != null){
            Controller.error("ProfileMenu error","username already exists");
        }else if(!(password.getText().matches("(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9]).{5,}"))){
            Controller.error("ProfileMenu error","password is weak");
        }else{
            App.getCurrentUser().setUserName(username.getText());
            App.getCurrentUser().setPassword(password.getText());
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText("Change username password");
            alert.setContentText("Are you sure about changes?");
            alert.showAndWait();
            new MainMenu().start(RegisterLoginMenu.stage);
        }
    }

    public void logout(MouseEvent mouseEvent) throws Exception {
        App.setCurrentUser(null);
        new RegisterLoginMenu().start(RegisterLoginMenu.stage);
    }

    public void deleteAccount(MouseEvent mouseEvent) throws Exception {
        App.deleteUser(App.getCurrentUser());
        new RegisterLoginMenu().start(RegisterLoginMenu.stage);
    }

    public void changeAvatarImage(MouseEvent mouseEvent) throws Exception {
        new ChangeAvatar().start(RegisterLoginMenu.stage);
    }

    public void back(MouseEvent mouseEvent) throws Exception {
        new MainMenu().start(RegisterLoginMenu.stage);
    }
}
