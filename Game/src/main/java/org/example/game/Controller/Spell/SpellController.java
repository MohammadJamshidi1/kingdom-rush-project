package org.example.game.Controller.Spell;

import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import org.example.game.Controller.Raider.RaiderController;
import org.example.game.Model.Spell.LittleBoySpell;
import org.example.game.Model.Spell.MagicSpell;
import org.example.game.Model.Spell.Spell;

import java.util.ArrayList;

public class SpellController implements Spell {

    private MagicSpell spell;

    private ArrayList<RaiderController> raiders;

    private ArrayList<VBox> vBoxes;

    @Override
    public int getPrice() {
        return spell.getCost();
    }

    @Override
    public void drop() {
        if (spell instanceof LittleBoySpell littleBoy){
//            fatBoySpellDrop(root);
        }
    }

    private void fatBoySpellDrop(AnchorPane root){
        for (VBox vBox : vBoxes){
            root.getChildren().remove(vBox);
        }
    }
}
