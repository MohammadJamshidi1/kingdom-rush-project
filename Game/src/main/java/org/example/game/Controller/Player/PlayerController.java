package org.example.game.Controller.Player;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import lombok.Getter;
import org.example.game.Controller.Raider.RaiderController;
import org.example.game.Controller.Spell.SpellController;
import org.example.game.Controller.Tower.TowerController;
import org.example.game.Database.Database;
import org.example.game.Exception.EmptyFieldException;
import org.example.game.Exception.InvalidFormatException;
import org.example.game.Exception.UserNotFound;
import org.example.game.Model.Player.Player;
import org.example.game.Model.Spell.LittleBoySpell;
import org.example.game.Model.Spell.MagicSpell;
import org.example.game.View.HelloController;
import org.example.game.View.Map1Controller;

import java.io.DataOutputStream;
import java.io.IOException;
import java.sql.ResultSet;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Getter
public class PlayerController {

    public static Map<SpellController, Integer> bagPack;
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

            HelloController.player = this;
            RaiderController.player = this;
            Map1Controller.player = this;

            SpellController.player = player;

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
                System.out.println(userPassword.getString("Password"));
                if (password.equals(userPassword.getString("Password"))){
                    player = new Player(username , password);

                    ResultSet userData = database.getUserInformation(username);

                    if (userData.next()){
                        player.setID(Integer.parseInt(userData.getString("ID")));
                        player.setLevel(Integer.parseInt(userData.getString("Level")));
                        player.setGems(Integer.parseInt(userData.getString("Gems")));
                    }

                    ResultSet bagPackSpells = database.getUserBagPack(player.getID());

                    while (bagPackSpells.next()){
                        String spellName = bagPackSpells.getString("Spell");
                        String  spellCount = bagPackSpells.getString("SpellCount");
                        for (SpellController spell : bagPack.keySet()){
                            if (spell.getSpell().getSpellName().equals(spellName)){
                                bagPack.put(spell , Integer.parseInt(spellCount));
                            }
                        }
                    }

                    HelloController.player = this;
                    RaiderController.player = this;
                    Map1Controller.player = this;

                    SpellController.player = player;

                    return "Success";
                }
                else {
                    return "Password is Wrong";
                }
            }

        }
    }

    public int buySpell(String spellName){
        SpellController magicSpell = bagPack.keySet().stream().filter(spell -> spell.getSpell().getSpellName().equals(spellName)).toList().getFirst();

        if (player.getGems() > magicSpell.getPrice()) {

            player.setGems(player.getGems() - magicSpell.getPrice());
            player.getBagPack().merge(magicSpell, 1, Integer::sum);

            database.updateUserGems(player.getGems() , player.getID());

            if (player.getBagPack().get(magicSpell) == 1){
                database.addSpellToBagPack(player.getID() , magicSpell.getSpell().getSpellName() , 1);
            }
            else {
                database.updateUserBagPack(player.getBagPack().get(magicSpell) , magicSpell.getSpell().getSpellName() , player.getID());
            }
            return magicSpell.getSpell().getCost();
        }

        return 0;
    }
}
