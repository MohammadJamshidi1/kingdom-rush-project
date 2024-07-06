package org.example.game.View;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import org.example.game.Controller.Player.PlayerController;

public class LoginController {

    @FXML
    private ImageView background;

    @FXML
    private VBox loginVbox;

    @FXML
    private Button login_btn;

    @FXML
    private Label password_lbl;

    @FXML
    private TextField password_txt;

    @FXML
    private AnchorPane root;

    @FXML
    private Label username_lbl;

    @FXML
    private TextField username_txt;


    @FXML
    void login(ActionEvent event) {
        String username = username_txt.getText();
        String password = password_txt.getText();

        PlayerController controller = new PlayerController();

        controller.login(username , password);
    }

}
