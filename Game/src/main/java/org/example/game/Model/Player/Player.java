package org.example.game.Model.Player;


import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Player {

    private int ID;
    private String name;
    private String password;
    private int level;
    private int gems;
//    private Map<>


    public Player(String name , String password , int level , int gems){
        this.name = name;
        this.password = password;
        this.level = level;
        this.gems = gems;
    }
}
