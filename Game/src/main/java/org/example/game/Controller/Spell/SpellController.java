package org.example.game.Controller.Spell;

import javafx.animation.PathTransition;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import lombok.Getter;
import lombok.Setter;
import org.example.game.Controller.Raider.RaiderController;
import org.example.game.Database.Database;
import org.example.game.Model.Player.Player;
import org.example.game.Model.Spell.*;

import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

@Getter
@Setter
public class SpellController implements Spell {

    public static Player player;

    public static AnchorPane root;

    public static Label coins;

    public static Label hearts;

    public static ArrayList<PathTransition> pathTransition = new ArrayList<>();

    public static ArrayList<Timeline> moveTimeLine = new ArrayList<>();

    private MagicSpell spell;

    private ArrayList<RaiderController> raiders;

    public ArrayList<VBox> raiderVBoxes;


    private int index = 0;


    @Override
    public int getPrice() {
        return spell.getCost();
    }

    @Override
    public void drop() {

        if (spell instanceof LittleBoySpell) {
            littleBoySpellDrop(root);
            player.getBagPack().merge(this, 1, (key, value) -> key - value);
            Database.getDatabase().updateUserBagPack(player.getBagPack().get(this), spell.getSpellName() , player.getID());

        } else if (spell instanceof FreezeSpell) {
            freezeSpellDrop();
            player.getBagPack().merge(this, 1, (key, value) -> key - value);
            Database.getDatabase().updateUserBagPack(player.getBagPack().get(this), spell.getSpellName() , player.getID());

        } else if (spell instanceof GoldBagSpell) {
            goldBagSpellDrop();
            player.getBagPack().merge(this, 1, (key, value) -> key - value);
            Database.getDatabase().updateUserBagPack(player.getBagPack().get(this), spell.getSpellName() , player.getID());

        } else if (spell instanceof HeartBoxSpell) {
            heartBoxSpellDrop();
            player.getBagPack().merge(this, 1, (key, value) -> key - value);
            Database.getDatabase().updateUserBagPack(player.getBagPack().get(this), spell.getSpellName() , player.getID());
        }
    }

    private void littleBoySpellDrop(AnchorPane root) {
        ArrayList<VBox> vBoxes = new ArrayList<>(raiderVBoxes);
        raiderVBoxes.clear();
        for (int i = 0; i < vBoxes.size(); i++) {
            VBox vBox = vBoxes.get(i);
            raiders.get(i).death(vBox);
        }

    }

    private void freezeSpellDrop() {
        for (int i = 0; i < moveTimeLine.size(); i++) {
            moveTimeLine.get(i).pause();
            pathTransition.get(i).pause();
        }

        Timer timer = new Timer();
        TimerTask task = new TimerTask() {
            @Override
            public void run() {
                for (int i = 0; i < moveTimeLine.size(); i++) {
                    PauseTransition pauseTransition = new PauseTransition();
                    pauseTransition.setDuration(Duration.millis(1000));
                    pauseTransition.play();
                    pauseTransition.setOnFinished(event -> {
                        moveTimeLine.get(index).play();
                        pathTransition.get(index).play();
                        index++;
                        if (index >= moveTimeLine.size()) {
                            index = 0;
                        }
                    });
                }

            }
        };

        timer.schedule(task, 5000);
    }

    private void goldBagSpellDrop() {
        coins.setText("" + (Integer.parseInt(coins.getText()) + 200));
    }

    private void heartBoxSpellDrop() {
        hearts.setText("" + (Integer.parseInt(hearts.getText() + 5)));

        if (Integer.parseInt(hearts.getText()) > 20) {
            hearts.setText("20");
        }
    }
}
