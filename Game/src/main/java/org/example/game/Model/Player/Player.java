package org.example.game.Model.Player;


import lombok.Getter;
import lombok.Setter;
import org.example.game.Controller.Player.PlayerController;
import org.example.game.Controller.Spell.SpellController;
import org.example.game.Model.Spell.*;
import org.example.game.View.Map1Controller;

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


    public Player(String name , String password){
        this.name = name;
        this.password = password;
        this.level = 1;
        this.gems = 100;
        this.bagPack = new HashMap<>();
        defaultBagPack();
    }

    private void defaultBagPack(){

        LittleBoySpell littleBoySpell = new LittleBoySpell("LittleBoy");
        FreezeSpell freezeSpell = new FreezeSpell("Freeze");
        GoldBagSpell goldBagSpell = new GoldBagSpell("GoldBag");
        HeartBoxSpell heartBoxSpell = new HeartBoxSpell("HeartBox");

        SpellController controller1 = new SpellController();
        controller1.setSpell(littleBoySpell);

        SpellController controller2 = new SpellController();
        controller2.setSpell(freezeSpell);

        SpellController controller3 = new SpellController();
        controller3.setSpell(goldBagSpell);

        SpellController controller4 = new SpellController();
        controller4.setSpell(heartBoxSpell);

        bagPack.put(controller1 , 0);
        bagPack.put(controller2 , 0);
        bagPack.put(controller3 , 0);
        bagPack.put(controller4 , 0);

        PlayerController.bagPack = bagPack;
        Map1Controller.bagPackItems = bagPack;
    }

}

