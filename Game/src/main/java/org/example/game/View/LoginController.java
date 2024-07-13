package org.example.game.View;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.game.Controller.Player.PlayerController;
import org.example.game.Exception.EmptyFieldException;
import org.example.game.HelloApplication;

import java.io.IOException;

public class LoginController {

    public static Stage stage;

    @FXML
    private PasswordField LoginPassword_txt;

    @FXML
    private TextField LoginUsername_txt;

    @FXML
    private TextField signupUsername_txt;

    @FXML
    private PasswordField SignupPassword_txt1;

    @FXML
    private ImageView background;

    @FXML
    private VBox loginVbox;

    @FXML
    private Button login_btn;

    @FXML
    private Button login_btn1;

    @FXML
    private Label login_lbl;

    @FXML
    private Label login_lbl1;

    @FXML
    private Label password_lbl;

    @FXML
    private Label password_lbl1;

    @FXML
    private AnchorPane root;

    @FXML
    private Label signup_lbl;

    @FXML
    private Label signup_lbl1;

    @FXML
    private Button start_btn;

    @FXML
    private Label username_lbl;

    @FXML
    private Label username_lbl1;

    @FXML
    private VBox signupVbox;

    @FXML
    private Button exit_btn;


    @FXML
    void signup(ActionEvent event) throws Exception {
        String username = signupUsername_txt.getText();
        String password = SignupPassword_txt1.getText();

        System.out.println(username);

        System.out.println(password);

        PlayerController controller = new PlayerController();

        String message = controller.signup(username , password);

        if (message.equals("Success")){
            signupVbox.setVisible(false);
            signupVbox.setDisable(false);
        }
    }
    @FXML
    void login(ActionEvent event) throws Exception {
        String username = LoginUsername_txt.getText();
        String password = LoginPassword_txt.getText();

        PlayerController controller = new PlayerController();

        String message = controller.login(username , password);

        if (message.equals("Success")){
            loginVbox.setVisible(false);
            loginVbox.setDisable(false);
        }
    }

    @FXML
    void signupPanel(MouseEvent event) {
        loginVbox.setDisable(true);
        loginVbox.setVisible(false);

        signupVbox.setVisible(true);
        signupVbox.setDisable(false);
    }


    @FXML
    void loginPanel(MouseEvent event) {
        signupVbox.setDisable(true);
        signupVbox.setVisible(false);

        loginVbox.setVisible(true);
        loginVbox.setDisable(false);
    }

    @FXML
    void start(ActionEvent event) throws IOException {
        FXMLLoader homePage = new FXMLLoader(HelloApplication.class.getResource("Pages/HomePage.fxml"));
        System.out.println("start clicked");

        Scene scene = new Scene(homePage.load());
        stage.setTitle("Home Page");
        stage.setScene(scene);
        stage.show();
    }


    @FXML
    void exit(ActionEvent event) {
        System.exit(0);
    }

}
