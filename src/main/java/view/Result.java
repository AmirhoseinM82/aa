package view;

import controller.Controller;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import model.App;

import java.net.URL;

public class Result extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        URL url = Result.class.getResource("/FXML/Result.fxml");
        BorderPane borderPane = FXMLLoader.load(url);
        VBox vBox = new VBox();
        if(App.getCurrentGame().winOrLose == 1) win(borderPane,vBox);
        else lose(borderPane,vBox);

        Button button = new Button("Back");
        EventHandler<ActionEvent> event = new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                try {
                    if(App.getCurrentUser().getUserName().equals("guest")){
                        new RegisterLoginMenu().start(RegisterLoginMenu.stage);
                    }else new MainMenu().start(RegisterLoginMenu.stage);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        };
        button.setOnAction(event);
        button.setStyle("-fx-effect: dropshadow( one-pass-box , rgba(0,0,0,0.9) , 1, 0.0 , 0 , 1 );");
        vBox.setAlignment(Pos.CENTER);
        vBox.getChildren().add(button);

        borderPane.setCenter(vBox);

        Scene scene = new Scene(borderPane);
        Controller.themeCheck(scene);
        stage.setScene(scene);
        stage.show();
    }

    public void win(BorderPane borderPane,VBox vBox){
        Text result = new Text("WIN");
        Text score = new Text("Score : " + App.getCurrentUser().getScore());
        result.setStyle("-fx-font-size: 40");
        score.setStyle("-fx-font-size: 40");
        borderPane.setStyle("-fx-background-color: green");
        vBox.getChildren().add(result);
        vBox.getChildren().add(score);
        Controller.scoreBoardType1(vBox);
    }
    public void lose(BorderPane borderPane,VBox vBox){
        Text result = new Text("LOSE");
        Text score = new Text("Score : " + App.getCurrentUser().getScore());
        result.setStyle("-fx-font-size: 40");
        score.setStyle("-fx-font-size: 40");
        borderPane.setStyle("-fx-background-color: red");
        vBox.getChildren().add(result);
        vBox.getChildren().add(score);
        Controller.scoreBoardType1(vBox);
    }
}
