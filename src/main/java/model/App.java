package model;

import view.Game;

import java.util.ArrayList;

public class App {
    private static ArrayList<User> users = new ArrayList<>();
    private static User currentUser;
    private static boolean darkMode = false;
    private static boolean buttonChange = false;
    private static Game currentGame;
    private static int mapNumber = 1;
    private static int hardnessRate = 2;
    private static int numberOfBalls = 12;
    private static int speed = 10;
    private static int scoreBoardType = 1;
    private static int freezeTimer = 5;
    private static String sound = "/MEDIA/Hip-Hop-Relax.mp3";

    public static User getUserByUsername(String username) {
        for(int i=0; i<users.size(); i++){
            if(users.get(i).getUserName().equals(username))
                return users.get(i);
        }
        return null;
    }

    public static void deleteUser(User user){
        for(int i=0; i<users.size(); i++){
            if(users.get(i).equals(user)) {
                users.remove(i);
                return;
            }
        }
    }

    public static void addUser(User user) {
        users.add(user);
    }

    public static User getCurrentUser() {
        return currentUser;
    }

    public static void setCurrentUser(User user) {
        currentUser = user;
    }

    public static ArrayList<User> getUsers() {
        return users;
    }

    public static void setUsers(ArrayList<User> users) {
        App.users = users;
    }

    public static boolean isDarkMode() {
        return darkMode;
    }

    public static void setDarkMode(boolean darkMode) {
        App.darkMode = darkMode;
    }

    public static boolean isButtonChange() {
        return buttonChange;
    }

    public static void setButtonChange(boolean buttonChange) {
        App.buttonChange = buttonChange;
    }

    public static Game getCurrentGame() {
        return currentGame;
    }

    public static void setCurrentGame(Game currentGame) {
        App.currentGame = currentGame;
    }

    public static int getMapNumber() {
        return mapNumber;
    }

    public static void setMapNumber(int mapNumber) {
        App.mapNumber = mapNumber;
    }

    public static int getHardnessRate() {
        return hardnessRate;
    }

    public static void setHardnessRate(int hardnessRate) {
        App.hardnessRate = hardnessRate;
    }

    public static int getNumberOfBalls() {
        return numberOfBalls;
    }

    public static void setNumberOfBalls(int numberOfBalls) {
        App.numberOfBalls = numberOfBalls;
    }

    public static int getSpeed() {
        return speed;
    }

    public static void setSpeed(int speed) {
        App.speed = speed;
    }

    public static int getScoreBoardType() {
        return scoreBoardType;
    }

    public static void setScoreBoardType(int scoreBoardType) {
        App.scoreBoardType = scoreBoardType;
    }

    public static int getFreezeTimer() {
        return freezeTimer;
    }

    public static void setFreezeTimer(int freezeTimer) {
        App.freezeTimer = freezeTimer;
    }

    public static String getSound() {
        return sound;
    }

    public static void setSound(String sound) {
        App.sound = sound;
    }
}
