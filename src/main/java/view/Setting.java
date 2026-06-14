package view;

import controller.Controller;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import model.App;

import java.net.URL;

public class Setting extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        URL url = RegisterLoginMenu.class.getResource("/FXML/Setting.fxml");
        BorderPane borderPane = FXMLLoader.load(url);
        Scene scene = new Scene(borderPane);
        Controller.themeCheck(scene);
        stage.setScene(scene);
        stage.show();
    }

    public void mute(MouseEvent mouseEvent) {
    }

    public void darkMode(MouseEvent mouseEvent) throws Exception {
        if(App.isDarkMode()) App.setDarkMode(false);
        else App.setDarkMode(true);
        new MainMenu().start(RegisterLoginMenu.stage);
    }

    public void languageChange(MouseEvent mouseEvent) {
    }

    public void buttonChange(MouseEvent mouseEvent) throws Exception {
        if(App.isButtonChange()) App.setButtonChange(false);
        else App.setButtonChange(true);
        new MainMenu().start(RegisterLoginMenu.stage);
    }

    public void back(MouseEvent mouseEvent) throws Exception {
        new MainMenu().start(RegisterLoginMenu.stage);
    }

    public void map1(MouseEvent mouseEvent) {
        App.setMapNumber(1);
    }

    public void map2(MouseEvent mouseEvent) {
        App.setMapNumber(2);
    }

    public void map3(MouseEvent mouseEvent) {
        App.setMapNumber(3);
    }

    public void hardnessRate1(MouseEvent mouseEvent) {
        App.getCurrentUser().setHardnessRate(1);
        App.setHardnessRate(1);
        App.setSpeed(5);
    }

    public void hardnessRate2(MouseEvent mouseEvent) {
        App.getCurrentUser().setHardnessRate(2);
        App.setHardnessRate(2);
        App.setSpeed(10);
    }

    public void hardnessRate3(MouseEvent mouseEvent) {
        App.getCurrentUser().setHardnessRate(3);
        App.setHardnessRate(3);
        App.setSpeed(15);
    }

    public void numberOfBalls1(MouseEvent mouseEvent) {
        App.getCurrentUser().setNumberOfBalls(8);
        App.setNumberOfBalls(8);
    }

    public void numberOfBalls2(MouseEvent mouseEvent) {
        App.getCurrentUser().setNumberOfBalls(12);
        App.setNumberOfBalls(12);
    }

    public void numberOfBalls3(MouseEvent mouseEvent) {
        App.getCurrentUser().setNumberOfBalls(16);
        App.setNumberOfBalls(16);
    }

    public void sound1(MouseEvent mouseEvent) {
        App.setSound("/MEDIA/Hip-Hop-Relax.mp3");
    }

    public void sound2(MouseEvent mouseEvent) {
        App.setSound("/MEDIA/Bliss-Sad-Ambient.mp3");
    }

    public void sound3(MouseEvent mouseEvent) {
        App.setSound("/MEDIA/Morning-Routine-Lofi-Study-Music.mp3");
    }
}
