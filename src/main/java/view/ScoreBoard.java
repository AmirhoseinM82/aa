package view;

import controller.Controller;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import model.App;
import model.User;

import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;

public class ScoreBoard extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        URL url = ScoreBoard.class.getResource("/FXML/ScoreBoard.fxml");
        BorderPane borderPane = FXMLLoader.load(url);

        if(App.getScoreBoardType()==1) scoreBoardType1(borderPane);
        else scoreBoardType2(borderPane);

        Scene scene = new Scene(borderPane);
        Controller.themeCheck(scene);
        stage.setScene(scene);
        stage.show();
    }

    public void scoreBoardType2(BorderPane borderPane){
        VBox vBox = new VBox();

        Text text1 = new Text("HardnessRate 1");
        vBox.getChildren().add(text1);

        ArrayList<User> users = App.getUsers();
        for (int i = 0; i < users.size(); i++) {
            for (int j = 1; j < users.size() - i; j++) {
                if (users.get(j - 1).getScore() < users.get(j).getScore())
                    Collections.swap(users, j - 1, j);
                else if (users.get(j - 1).getScore() == users.get(j).getScore()) {
                    if (users.get(j - 1).getEndGameTime() < users.get(j).getEndGameTime())
                        Collections.swap(users, j - 1, j);
                }
            }
        }

        int counter1=0;
        for(int i=0; i< users.size();i++){
            if(users.get(i).getHardnessRate()==1) {
                counter1++;
                Text text = new Text(counter1 + "." + users.get(i).getUserName() + " score : " + users.get(i).getScore()+" time :" + users.get(i).getEndGameTime());
                if (i == 0) text.setFill(Color.GOLD);
                if (i == 1) text.setFill(Color.GREENYELLOW);
                if (i == 2) text.setFill(Color.FORESTGREEN);
                vBox.getChildren().add(text);
            }
            if(counter1==10) break;
        }
        Text text2 = new Text("HardnessRate 2");
        vBox.getChildren().add(text2);
        int counter2=0;
        for(int i=0; i< users.size();i++){
            if(users.get(i).getHardnessRate()==2) {
                counter2++;
                Text text = new Text(counter2 + "." + users.get(i).getUserName() + " score : " + users.get(i).getScore()+" time :" + users.get(i).getEndGameTime());
                if (i == 0) text.setFill(Color.GOLD);
                if (i == 1) text.setFill(Color.GREENYELLOW);
                if (i == 2) text.setFill(Color.FORESTGREEN);
                vBox.getChildren().add(text);
            }
            if(counter2 == 10) break;
        }
        Text text3 = new Text("HardnessRate 3");
        vBox.getChildren().add(text3);
        int counter3=0;
        for(int i=0; i< users.size();i++){
            if(users.get(i).getHardnessRate()==3) {
                counter3++;
                Text text = new Text(counter3 + "." + users.get(i).getUserName() + " score : " + users.get(i).getScore() +" time :" + users.get(i).getEndGameTime());
                if (i == 0) text.setFill(Color.GOLD);
                if (i == 1) text.setFill(Color.GREENYELLOW);
                if (i == 2) text.setFill(Color.FORESTGREEN);
                vBox.getChildren().add(text);
            }
            if(counter3==10) break;
        }

        Button button = new Button("Back");
        EventHandler<ActionEvent> event = new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                try {
                    App.setScoreBoardType(1);
                    new MainMenu().start(RegisterLoginMenu.stage);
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
    }

    public void scoreBoardType1(BorderPane borderPane){
        VBox vBox = new VBox();

        ArrayList<User> users = App.getUsers();
        for (int i = 0; i < users.size(); i++) {
            for (int j = 1; j < users.size() - i; j++) {
                if (users.get(j - 1).getScore() < users.get(j).getScore())
                    Collections.swap(users, j - 1, j);
                else if (users.get(j - 1).getScore() == users.get(j).getScore()) {
                    if (users.get(j - 1).getEndGameTime() < users.get(j).getEndGameTime())
                        Collections.swap(users, j - 1, j);
                }
            }
        }

        for(int i=0; i< users.size();i++){

            Text text = new Text(i+1+"."+users.get(i).getUserName()+" score : "+users.get(i).getScore()+" time :" + users.get(i).getEndGameTime());
            if(i==0) text.setFill(Color.GOLD);
            if(i==1) text.setFill(Color.GREENYELLOW);
            if(i==2) text.setFill(Color.FORESTGREEN);
            vBox.getChildren().add(text);

            if(i==9) break;
        }

        Button button = new Button("Back");
        EventHandler<ActionEvent> event = new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                try {
                    new MainMenu().start(RegisterLoginMenu.stage);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        };
        button.setOnAction(event);
        button.setStyle("-fx-effect: dropshadow( one-pass-box , rgba(0,0,0,0.9) , 1, 0.0 , 0 , 1 );");

        Button button1 = new Button("ScoreBoard2");
        EventHandler<ActionEvent> event1 = new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                try {
                    App.setScoreBoardType(2);
                    new ScoreBoard().start(RegisterLoginMenu.stage);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        };
        button1.setOnAction(event1);
        button1.setStyle("-fx-effect: dropshadow( one-pass-box , rgba(0,0,0,0.9) , 1, 0.0 , 0 , 1 );");

        vBox.setAlignment(Pos.CENTER);
        vBox.getChildren().add(button);
        vBox.getChildren().add(button1);

        borderPane.setCenter(vBox);
    }
}
