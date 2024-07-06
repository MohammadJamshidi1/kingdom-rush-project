package org.example.game.Controller.Player;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import org.example.game.Model.Player.Player;

import java.io.DataOutputStream;
import java.io.IOException;
import java.sql.ResultSet;
import java.util.regex.Pattern;

public class PlayerController {

    private Player player;


    public void signup(String username , String password){
        String message = checkPasswordStrength(password);
        if (username.isEmpty()){
//            throw new EmptyFieldException("Username Can Not Be Empty");
        }
        else if (password.isEmpty()){
//            throw new EmptyFieldException("Password Can Not Be Empty");
        }
        else if (message.equals("Weak Password")){
//            throw new InvalidFormatException(message);
        }
        else {

//            if (result.equals("Success")){
//                SendMessageController.username = username;
//                HelloApplication.users.add(username);
//                FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("chatPage.fxml"));
//                try {
//                    Scene scene = new Scene(fxmlLoader.load(), 700, 500);
//                    ChatPage.chatPage = fxmlLoader.getController();
//                    HelloApplication.getStage().setScene(scene);
//                    HelloApplication.getStage().setTitle("Chat");
//                    HelloApplication.getStage().show();
//                } catch (IOException e) {
//
//                }
//            }
        }
    }

    public String checkPasswordStrength(String password){
        if(!(Pattern.matches("^(?=[a-zA-Z0-9])(?=.*[A-Z])(?=.*[a-z])(?=.*[a-zA-Z])(?=.*\\d).{8,}$" , password)) || (Pattern.matches(".*123.*" , password) || Pattern.matches(".*321.*" , password))){
            return "Weak Password";
        }
        if(Pattern.matches("^(?=[a-zA-Z0-9])(?=.*[A-Z].*[A-Z])(?=.*[@.!#$*])(?=.*[0-9].*[0-9])(?=.*[a-z].*[a-z].*[a-z])(?=.*[a-zA-Z])(?=.*\\d).{8,}$" , password)){
            return "Password strength : Strong";
        }
        return "Password strength : good";
    }



    public void login(String username , String password) {

        if (username.isEmpty()) {
//            throw new EmptyFieldException("Username Can Not Be Empty");
        } else if (password.isEmpty()) {
//            throw new EmptyFieldException("Password Can Not Be Empty");
        } else {

//            if (message.equals("Password is Correct")) {
//                System.out.println("username is : " + username);
//
//            }


//            ResultSet userPassword = Database.getDatabase().getUserPassword(username);
//            boolean user = userPassword.next();
//            if (!user){
//                dos.writeUTF("Username Not Found");
//            }
//            else {
//                if (password.equals(userPassword.getString("Password"))){
//                    dos.writeUTF("Password is Correct");
//                    HelloApplication.usersSockets.put(username , socket);
//                }
//                else {
//                    dos.writeUTF("Password is Wrong");
//                }
//            }

        }
    }
}
