package org.example.game.Controller.Player;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import org.example.game.Database.Database;
import org.example.game.Exception.EmptyFieldException;
import org.example.game.Exception.InvalidFormatException;
import org.example.game.Exception.UserNotFound;
import org.example.game.Model.Player.Player;

import java.io.DataOutputStream;
import java.io.IOException;
import java.sql.ResultSet;
import java.util.regex.Pattern;

public class PlayerController {

    private Player player;

    private Database database = Database.getDatabase();


    public String  signup(String username , String password) throws Exception {
        String message = checkPasswordStrength(password);
        if (username.isEmpty()){
            throw new EmptyFieldException("Username Can Not Be Empty");
        }
        else if (password.isEmpty()){
            throw new EmptyFieldException("Password Can Not Be Empty");
        }
        else if (message.equals("Weak Password")){
            throw new InvalidFormatException(message);
        }
        else {

            player = new Player(username , password);

            database.addNewUser(username , password , player.getLevel() , player.getGems());

            ResultSet id = database.getUserID(username);

            if (id.next()){
                player.setID(Integer.parseInt(id.getString("ID")));
            }

            return "Success";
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



    public String login(String username , String password) throws Exception {

        if (username.isEmpty()) {
            throw new EmptyFieldException("Username Can Not Be Empty");
        } else if (password.isEmpty()) {
            throw new EmptyFieldException("Password Can Not Be Empty");
        } else {

            ResultSet userPassword = database.getUserPassword(username);
            boolean user = userPassword.next();
            if (!user){
                throw new UserNotFound("Username Not Found");
            }
            else {
                System.out.println(password);
                System.out.println(userPassword.getString("Password"));
                if (password.equals(userPassword.getString("Password"))){
                    player = new Player(username , password);

                    ResultSet userData = database.getUserInformation(username);

                    if (userData.next()){
                        player.setID(Integer.parseInt(userData.getString("ID")));
                        player.setLevel(Integer.parseInt(userData.getString("Level")));
                        player.setGems(Integer.parseInt(userData.getString("Gems")));
                    }

                    ResultSet bagPack = database.getUserBagPack(player.getID());

//                    while (bagPack.next()){
//                        (bagPack.getString("Spell"));
//                        System.out.println(bagPack.getString("SpellCount"));
//                    }



                    return "Success";
                }
                else {
                    return "Password is Wrong";
                }
            }

        }
    }
}
