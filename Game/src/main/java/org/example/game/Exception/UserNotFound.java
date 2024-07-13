package org.example.game.Exception;

public class UserNotFound extends Exception {

    public UserNotFound(){
        super("User Not Found");
    }

    public UserNotFound(String message){
        super(message);
    }
}
