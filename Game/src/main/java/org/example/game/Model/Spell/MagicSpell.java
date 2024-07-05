package org.example.game.Model.Spell;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
abstract public class MagicSpell implements Spell{

    private String spellName;
    private int cost;

    public MagicSpell(String spellName , int cost){
        this.spellName = spellName;
        this.cost = cost;
    }


    @Override
    public int getPrice() {
        return getPrice();
    }
}
