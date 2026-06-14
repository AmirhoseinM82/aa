package controller;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Text;
import javafx.scene.transform.Rotate;
import model.App;
import model.User;
import view.MainMenu;
import view.RegisterLoginMenu;
import view.ScoreBoard;
import view.ShootingAnimation;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;

public class Controller {
    public static void error(String header,String content){
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }

    public static void saveUsersInJSON() throws IOException {
        FileWriter fileWriter = new FileWriter("usersData.json");
        fileWriter.write(new Gson().toJson(App.getUsers()));
        fileWriter.close();
    }

    public static void initializeUsers() throws IOException {
        String json = null;
        json = new String(Files.readAllBytes(Paths.get("usersData.json")));
        ArrayList<User> users = new Gson().fromJson(json,new TypeToken<ArrayList<User>>(){}.getType());
        if (users!=null)
            App.setUsers(users);
    }

    public static void emptyUserJSOn() throws IOException {
        FileWriter fileWriter = new FileWriter("usersData.json");
        fileWriter.write("");
        fileWriter.close();
    }

    public static void themeCheck(Scene scene){
        if(App.isDarkMode())
            scene.getStylesheets().add(RegisterLoginMenu.class.getResource("/CSS/StyleDark.css").toExternalForm());
        else scene.getStylesheets().add(RegisterLoginMenu.class.getResource("/CSS/Style.css").toExternalForm());
        if(App.isButtonChange()) {
            if (App.isDarkMode())
                scene.getStylesheets().add(RegisterLoginMenu.class.getResource("/CSS/StyleButton2.css").toExternalForm());
            else scene.getStylesheets().add(RegisterLoginMenu.class.getResource("/CSS/StyleButton1.css").toExternalForm());
        }
    }



    public static void shoot(Pane gamePane, Rotate rotate,int v,int v1) {
        Circle circle1 = new Circle(v,v1,10);
        gamePane.getChildren().add(circle1);
        ShootingAnimation shootingAnimation = new ShootingAnimation(gamePane,circle1,rotate);
        shootingAnimation.play();
    }

    public static void gameMap1(Pane gamePane,ArrayList<Circle> circles,ArrayList<Line> lines){
        Circle circle = new Circle(300.0f, 200.0f, 50.f);
        gamePane.getChildren().add(circle);

        Line line1 = new Line(300,200,300,330);
        Circle circle1 = new Circle(300,330,10);
        circles.add(circle1);
        lines.add(line1);
        gamePane.getChildren().add(line1);
        gamePane.getChildren().add(circle1);

        Line line2 = new Line(300,200,380,300);
        Circle circle2 = new Circle(380,300,10);
        circles.add(circle2);
        lines.add(line2);
        gamePane.getChildren().add(line2);
        gamePane.getChildren().add(circle2);

        Line line3 = new Line(300,200,220,300);
        Circle circle3 = new Circle(220,300,10);
        circles.add(circle3);
        lines.add(line3);
        gamePane.getChildren().add(line3);
        gamePane.getChildren().add(circle3);

        Line line4 = new Line(300,200,300,70);
        Circle circle4 = new Circle(300,70,10);
        circles.add(circle4);
        lines.add(line4);
        gamePane.getChildren().add(line4);
        gamePane.getChildren().add(circle4);

        Line line5 = new Line(300,200,220,100);
        Circle circle5 = new Circle(220,100,10);
        circles.add(circle5);
        lines.add(line5);
        gamePane.getChildren().add(line5);
        gamePane.getChildren().add(circle5);
    }

    public static void gameMap2(Pane gamePane,ArrayList<Circle> circles,ArrayList<Line> lines){
        Circle circle = new Circle(300.0f, 200.0f, 50.f);
        gamePane.getChildren().add(circle);

        Line line1 = new Line(300,200,300,330);
        Circle circle1 = new Circle(300,330,10);
        circles.add(circle1);
        lines.add(line1);
        gamePane.getChildren().add(line1);
        gamePane.getChildren().add(circle1);

        Line line2 = new Line(300,200,300,70);
        Circle circle2 = new Circle(300,70,10);
        circles.add(circle2);
        lines.add(line2);
        gamePane.getChildren().add(line2);
        gamePane.getChildren().add(circle2);

        Line line3 = new Line(300,200,170,200);
        Circle circle3 = new Circle(170,200,10);
        circles.add(circle3);
        lines.add(line3);
        gamePane.getChildren().add(line3);
        gamePane.getChildren().add(circle3);

        Line line4 = new Line(300,200,430,200);
        Circle circle4 = new Circle(430,200,10);
        circles.add(circle4);
        lines.add(line4);
        gamePane.getChildren().add(line4);
        gamePane.getChildren().add(circle4);

        Line line5 = new Line(300,200,220,100);
        Circle circle5 = new Circle(220,100,10);
        circles.add(circle5);
        lines.add(line5);
        gamePane.getChildren().add(line5);
        gamePane.getChildren().add(circle5);
    }

    public static void gameMap3(Pane gamePane,ArrayList<Circle> circles,ArrayList<Line> lines){
        Circle circle = new Circle(300.0f, 200.0f, 50.f);
        gamePane.getChildren().add(circle);

        Line line1 = new Line(300,200,300,330);
        Circle circle1 = new Circle(300,330,10);
        circles.add(circle1);
        lines.add(line1);
        gamePane.getChildren().add(line1);
        gamePane.getChildren().add(circle1);

        Line line2 = new Line(300,200,220,300);
        Circle circle2 = new Circle(220,300,10);
        circles.add(circle2);
        lines.add(line2);
        gamePane.getChildren().add(line2);
        gamePane.getChildren().add(circle2);

        Line line3 = new Line(300,200,180,250);
        Circle circle3 = new Circle(180,250,10);
        circles.add(circle3);
        lines.add(line3);
        gamePane.getChildren().add(line3);
        gamePane.getChildren().add(circle3);

        Line line4 = new Line(300,200,170,200);
        Circle circle4 = new Circle(170,200,10);
        circles.add(circle4);
        lines.add(line4);
        gamePane.getChildren().add(line4);
        gamePane.getChildren().add(circle4);

        Line line5 = new Line(300,200,180,150);
        Circle circle5 = new Circle(180,150,10);
        circles.add(circle5);
        lines.add(line5);
        gamePane.getChildren().add(line5);
        gamePane.getChildren().add(circle5);
    }

    public static void scoreBoardType1(VBox vBox1){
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

        vBox.setAlignment(Pos.CENTER);

        vBox1.getChildren().add(vBox);
    }

}
