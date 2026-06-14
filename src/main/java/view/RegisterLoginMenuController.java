package view;

import controller.Controller;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import model.App;
import model.User;

public class RegisterLoginMenuController {
    public PasswordField password;
    public TextField username;

    public void register(MouseEvent mouseEvent) throws Exception {
        if(username.getText().length() < 4){
            Controller.error("register/login error","username length is less than 4");
        }else if(App.getUserByUsername(username.getText()) != null){
            Controller.error("register/login error","username already exists");
        }else if(!(password.getText().matches("(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9]).{5,}"))){
            Controller.error("register/login error","password is weak");
        }else{
            User user = new User(username.getText(),password.getText());
            App.addUser(user);
            App.setCurrentUser(user);
            new MainMenu().start(RegisterLoginMenu.stage);
        }
    }

    public void Login(MouseEvent mouseEvent) throws Exception {
        if(App.getUserByUsername(username.getText()) == null){
            Controller.error("register/login error","Username Does not exist");
        }else if(!(App.getUserByUsername(username.getText()).getPassword().equals(password.getText()))){
            Controller.error("register/login error","Incorrect password");
        }else{
            App.setCurrentUser(App.getUserByUsername(username.getText()));
            new MainMenu().start(RegisterLoginMenu.stage);
        }
    }

    public void guest(MouseEvent mouseEvent) throws Exception {
        User guest = new User("guest","guest");
        App.setCurrentUser(guest);
        Game game = new Game();
        App.setCurrentGame(game);
        game.start(RegisterLoginMenu.stage);
    }
}
