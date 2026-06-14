package model;

import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;

import java.io.FileInputStream;

public class Avatar extends Rectangle {
    public Avatar(int a){
        super(1,1,85,85);
        this.setFill(new ImagePattern(new Image(Avatar.class.getResource("/IMAGES/Man 0"+a+".jpg").toExternalForm())));
    }
    public Avatar(Image image){
        super(1,1,85,85);
        this.setFill(new ImagePattern(image));
    }
    public Avatar(String path){
        super(1,1,85,85);
        this.setFill(new ImagePattern(new Image(path)));
    }

}
