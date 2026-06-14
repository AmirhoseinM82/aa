package model;

import javafx.scene.image.Image;

import java.io.FileInputStream;

public class User {
    private String username;
    private String password;
    private int score;
    private String avatarPath;
    private int hardnessRate = 2;
    private int numberOfBalls = 12;
    private int freezeTimer = 5;
    private int speed = 10;
    private int endGameTime;

    public User(String userName, String password) {
        this.username = userName;
        this.password = password;
        this.score = 0;
        this.avatarPath = Avatar.class.getResource("/IMAGES/Man 0"+((int)(Math.random() * (4 - 1)) + 1)+".jpg").toExternalForm();
    }

    public String getUserName() {
        return username;
    }

    public void setUserName(String userName) {
        this.username = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }


    public String getAvatarPath() {
        return avatarPath;
    }

    public void setAvatarPath(String avatarPath) {
        this.avatarPath = avatarPath;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getHardnessRate() {
        return hardnessRate;
    }

    public void setHardnessRate(int hardnessRate) {
        this.hardnessRate = hardnessRate;
    }

    public int getNumberOfBalls() {
        return numberOfBalls;
    }

    public void setNumberOfBalls(int numberOfBalls) {
        this.numberOfBalls = numberOfBalls;
    }

    public int getFreezeTimer() {
        return freezeTimer;
    }

    public void setFreezeTimer(int freezeTimer) {
        this.freezeTimer = freezeTimer;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public int getEndGameTime() {
        return endGameTime;
    }

    public void setEndGameTime(int endGameTime) {
        this.endGameTime = endGameTime;
    }
}
