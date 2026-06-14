package view;

import controller.Controller;
import javafx.animation.KeyFrame;
import javafx.animation.RotateTransition;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Shape;
import javafx.scene.text.Text;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;
import javafx.util.Duration;
import model.App;

import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;


public class Game extends Application {

    public ArrayList<Circle> circles = new ArrayList<>();
    public ArrayList<Line> lines = new ArrayList<>();
    public ArrayList<Timeline> timelines = new ArrayList<>();
    public Pane gamePane;
    public Text score;
    public Text remainingBalls;
    public int winOrLose = 1;
    public int maximumBalls = App.getNumberOfBalls();
    public int rotateAngle = 1;
    public int hardnessRate = App.getHardnessRate();
    public Timeline fiveSecondsWonder;
    public Timeline oneSecondWonder;
    public MediaPlayer mediaPlayer;
    public Text timer;
    public int timerSeconds = 60;
    public int v = 300;
    public int v1 = 500;
    public int angle = 0;


    @Override
    public void start(Stage stage) throws Exception {
        URL url = Game.class.getResource("/FXML/Game.fxml");
        gamePane = FXMLLoader.load(url);

        ProgressBar progressBar = new ProgressBar(0);
        score = new Text(360, 50,
                App.getCurrentUser().getUserName() +"'s score :" + App.getCurrentUser().getScore());
        remainingBalls = new Text(360, 50, "Remaining balls : "+App.getNumberOfBalls());
        remainingBalls.setFill(Color.RED);
        timer = new Text("00 : "+ timerSeconds);

        Button mute = new Button("Mute");
        Button play = new Button("Play");

        EventHandler<ActionEvent> event = new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                try {
                    mediaPlayer.stop();
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        };
        mute.setOnAction(event);
        EventHandler<ActionEvent> event1 = new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                try {
                    mediaPlayer.play();
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        };
        play.setOnAction(event1);


        Media media = new Media(getClass().getResource(App.getSound()).toString());
        mediaPlayer = new MediaPlayer(media);
        mediaPlayer.setAutoPlay(true);


        Rotate rotate = new Rotate();
        Circle circle = createCircle(gamePane,rotate,progressBar);
        gamePane.getChildren().add(circle);

        VBox vBox = new VBox();

        vBox.setAlignment(Pos.CENTER);
        vBox.getChildren().add(timer);
        vBox.getChildren().add(score);
        vBox.setSpacing(20);

        vBox.getChildren().add(progressBar);
        vBox.getChildren().add(remainingBalls);
        vBox.getChildren().add(mute);
        vBox.getChildren().add(play);

        gamePane.getChildren().add(vBox);


        if(App.getMapNumber() == 1)
            Controller.gameMap1(gamePane,circles,lines);
        else if(App.getMapNumber() == 2)
            Controller.gameMap2(gamePane,circles,lines);
        else Controller.gameMap3(gamePane,circles,lines);



        fiveSecondsWonder = new Timeline(
                new KeyFrame(Duration.seconds(5),
                        new EventHandler<ActionEvent>() {
                            @Override
                            public void handle(ActionEvent event) {
                                if(App.getNumberOfBalls()<=maximumBalls*0.75) {
                                    if (rotateAngle == 1) {
                                        rotateAngle = -1;
                                        rotate.setAngle(-1);
                                    } else {
                                        rotateAngle = 1;
                                        rotate.setAngle(1);
                                    }
                                }
                            }
                        }));
        fiveSecondsWonder.setCycleCount(Timeline.INDEFINITE);
        fiveSecondsWonder.play();

        oneSecondWonder = new Timeline(
                new KeyFrame(Duration.seconds(1),
                        new EventHandler<ActionEvent>() {
                            @Override
                            public void handle(ActionEvent event) {
                                timerSeconds -= 1;
                                timer.setText("00 : "+timerSeconds);
                                if(timerSeconds == 0){
                                    try {
                                        App.getCurrentGame().winOrLose = 1;
                                        App.setNumberOfBalls(13);
                                        for(int i=0; i<App.getCurrentGame().timelines.size();i++){
                                            App.getCurrentGame().timelines.get(i).stop();
                                        }
                                        App.getCurrentGame().fiveSecondsWonder.stop();
                                        App.getCurrentGame().oneSecondWonder.stop();
                                        App.getCurrentGame().mediaPlayer.stop();
                                        App.getCurrentUser().setEndGameTime(timerSeconds);
                                        new Result().start(RegisterLoginMenu.stage);
                                    } catch (Exception e) {
                                        throw new RuntimeException(e);
                                    }
                                }
                                if(App.getNumberOfBalls()<=maximumBalls*0.75) {
                                    if (App.getCurrentGame().circles.get(0).getRadius() == 10) {
                                        for(int i=0; i<App.getCurrentGame().circles.size(); i++){
                                            App.getCurrentGame().circles.get(i).setRadius(12);
                                            if(App.getNumberOfBalls()<=maximumBalls*0.5){
                                                App.getCurrentGame().circles.get(i).setFill(Color.WHITESMOKE);
                                                App.getCurrentGame().lines.get(i).setStroke(Color.WHITESMOKE);
                                            }
                                        }
                                    } else {
                                        for(int i=0; i<App.getCurrentGame().circles.size(); i++){
                                            App.getCurrentGame().circles.get(i).setRadius(10);
                                            if(App.getNumberOfBalls()<=maximumBalls*0.5){
                                                App.getCurrentGame().circles.get(i).setFill(Color.BLACK);
                                                App.getCurrentGame().lines.get(i).setStroke(Color.BLACK);
                                            }
                                        }
                                    }
                                }
                            }
                        }));
        oneSecondWonder.setCycleCount(Timeline.INDEFINITE);
        oneSecondWonder.play();



        rotate.setAngle(1);
        rotate.setPivotX(300);
        rotate.setPivotY(200);

        Scene scene = new Scene(gamePane);
        stage.setScene(scene);

        gamePane.getChildren().get(0).requestFocus();

        setMeteoriteTimeLine(gamePane, rotate, App.getSpeed());
        Controller.themeCheck(scene);
        stage.show();

    }


    public static void setMeteoriteTimeLine(Pane gamePane,Rotate rotate,int v) {
        for(int i=3;i<gamePane.getChildren().size();i++){
            int finalI = i;
            Timeline timeline = new Timeline(new KeyFrame(Duration.millis(v),
                    actionEvent -> gamePane.getChildren().get(finalI).getTransforms().addAll(rotate)));

            timeline.setCycleCount(-1);

            timeline.play();
            App.getCurrentGame().timelines.add(timeline);
        }
    }

    public Circle createCircle(Pane gamePane,Rotate rotate,ProgressBar progressBar){
        Circle circle = new Circle(300,500,10);
        circle.setOnKeyPressed(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent keyEvent) {
                String keyName = keyEvent.getCode().getName();
                if(keyName.equals("Space")){
                    Media media1 = new Media(getClass().getResource("/MEDIA/Ding.mp3").toString());
                    MediaPlayer mediaPlayer1 = new MediaPlayer(media1);
                    mediaPlayer1.setAutoPlay(true);
                    mediaPlayer1.setCycleCount(1);
                    Controller.shoot(gamePane,rotate,v,v1);
                    progressBar.setProgress(progressBar.getProgress()+0.2);
                }else if(keyName.equals("Tab")){
                    if(progressBar.getProgress()>=1) {


                        Timer timer = new Timer();
                        TimerTask task = new TimerTask()
                        {
                            public void run()
                            {
                                for(int i=0; i<App.getCurrentGame().timelines.size();i++){
                                    App.getCurrentGame().timelines.get(i).stop();
                                }
                                Game.setMeteoriteTimeLine(gamePane,rotate,App.getSpeed());
                                progressBar.setProgress(0);
                            }

                        };
                        timer.schedule(task,App.getFreezeTimer()* 1000L);

                        for(int i=0; i<App.getCurrentGame().timelines.size();i++){
                            App.getCurrentGame().timelines.get(i).stop();
                        }
                        Game.setMeteoriteTimeLine(gamePane,rotate,App.getSpeed()+10);
                        progressBar.setProgress(0);
                    }
                }else if(keyName.equals("Right")){
                    if(App.getNumberOfBalls()<=maximumBalls*0.25){
                        circle.setCenterX(circle.getCenterX()+10);
                        v+=10;
                    }
                }else if(keyName.equals("Left")){
                    if(App.getNumberOfBalls()<=maximumBalls*0.25){
                        circle.setCenterX(circle.getCenterX()-10);
                        v-=10;
                    }
                }
            }
        });
        return circle;
    }

}
