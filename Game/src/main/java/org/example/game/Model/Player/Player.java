package org.example.game.Model.Player;


import lombok.Getter;
import lombok.Setter;
import org.example.game.Controller.Raider.RaiderController;
import org.example.game.Controller.Spell.SpellController;

import java.util.HashMap;
import java.util.Map;

@Setter
@Getter
public class Player {

    private int ID;
    private String name;
    private String password;
    private int level;
    private int gems;
    private Map<SpellController, Integer> bagPack;

    private static int usersID = 1;


    public Player(String name , String password , int gems){
        this.ID = usersID;
        this.name = name;
        this.password = password;
        this.level = 1;
        this.gems = gems;
        this.bagPack = new HashMap<>();
        usersID++;
    }
}
