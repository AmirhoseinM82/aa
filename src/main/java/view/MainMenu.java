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

public class MainMenu extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        URL url = MainMenu.class.getResource("/FXML/MainMenu.fxml");
        BorderPane borderPane = FXMLLoader.load(url);
        Scene scene = new Scene(borderPane);
        Controller.themeCheck(scene);
        stage.setScene(scene);
        stage.show();
    }

    public void startNewGame(MouseEvent mouseEvent) throws Exception {
        Game game = new Game();
        App.setCurrentGame(game);
        game.start(RegisterLoginMenu.stage);
    }

    public void resume(MouseEvent mouseEvent) {
    }

    public void scoreBoard(MouseEvent mouseEvent) throws Exception {
        new ScoreBoard().start(RegisterLoginMenu.stage);
    }

    public void setting(MouseEvent mouseEvent) throws Exception {
        new Setting().start(RegisterLoginMenu.stage);
    }

    public void exit(MouseEvent mouseEvent) throws Exception {
        new RegisterLoginMenu().start(RegisterLoginMenu.stage);
    }

    public void profileMenu(MouseEvent mouseEvent) throws Exception {
        new ProfileMenu().start(RegisterLoginMenu.stage);
    }
}
