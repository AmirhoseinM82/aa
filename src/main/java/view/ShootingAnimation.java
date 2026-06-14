package view;

import controller.Controller;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.animation.Transition;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.transform.Rotate;
import javafx.scene.transform.Transform;
import javafx.util.Duration;
import model.App;

public class ShootingAnimation extends Transition {

    private Pane pane;
    private Circle circle;
    private Rotate rotate;

    public ShootingAnimation(Pane pane, Circle circle,Rotate rotate){
        this.pane = pane;
        this.circle = circle;
        this.rotate = rotate;
        this.setCycleDuration(Duration.millis(10));
        this.setCycleCount(-1);
    }
    @Override
    protected void interpolate(double v) {
        double y = circle.getCenterY() - 10;
        double x = circle.getCenterX() + 10*Math.tan(App.getCurrentGame().angle);


        if (y == 340) {

            for(int i=0; i<App.getCurrentGame().circles.size(); i++){
                if(App.getCurrentGame().circles.get(i).getBoundsInParent().intersects(circle.getLayoutBounds())){
                    try {
                        App.getCurrentGame().winOrLose = 0;
                        App.setNumberOfBalls(13);
                        for(int j=0; j<App.getCurrentGame().timelines.size();j++){
                            App.getCurrentGame().timelines.get(j).stop();
                        }
                        App.getCurrentGame().fiveSecondsWonder.stop();
                        App.getCurrentGame().oneSecondWonder.stop();
                        App.getCurrentGame().mediaPlayer.stop();
                        App.getCurrentUser().setEndGameTime(App.getCurrentGame().timerSeconds);
                        new Result().start(RegisterLoginMenu.stage);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }

            }

            App.getCurrentUser().setScore(App.getCurrentUser().getScore()+10);
            App.setNumberOfBalls(App.getNumberOfBalls()-1);
            App.getCurrentGame().remainingBalls.setText("Remaining balls : "+App.getNumberOfBalls());
            App.getCurrentGame().score.setText(App.getCurrentUser().getUserName() +"'s score :" + App.getCurrentUser().getScore());

            if(App.getNumberOfBalls() == App.getCurrentGame().maximumBalls*0.75){
                App.getCurrentGame().remainingBalls.setFill(Color.ORANGE);
            }else if(App.getNumberOfBalls() == App.getCurrentGame().maximumBalls*0.5){
                App.getCurrentGame().remainingBalls.setFill(Color.YELLOW);
            }else if(App.getNumberOfBalls() == App.getCurrentGame().maximumBalls*0.25){
                App.getCurrentGame().remainingBalls.setFill(Color.GREEN);
            }

            if(App.getNumberOfBalls() == 0){
                try {
                    App.getCurrentGame().winOrLose = 1;
                    App.setNumberOfBalls(13);
                    for(int i=0; i<App.getCurrentGame().timelines.size();i++){
                        App.getCurrentGame().timelines.get(i).stop();
                    }
                    App.getCurrentGame().fiveSecondsWonder.stop();
                    App.getCurrentGame().oneSecondWonder.stop();
                    App.getCurrentGame().mediaPlayer.stop();
                    App.getCurrentUser().setEndGameTime(App.getCurrentGame().timerSeconds);
                    new Result().start(RegisterLoginMenu.stage);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }

            for(int i=0; i<App.getCurrentGame().timelines.size();i++){
                App.getCurrentGame().timelines.get(i).stop();
            }

            App.getCurrentGame().circles.add(circle);
            Line line = new Line(300,200,300,330);
            App.getCurrentGame().lines.add(line);
            pane.getChildren().add(line);
            Game.setMeteoriteTimeLine(pane,rotate,App.getSpeed());
            this.stop();
        }

        circle.setCenterY(y);
        circle.setCenterX(x);
    }

}
