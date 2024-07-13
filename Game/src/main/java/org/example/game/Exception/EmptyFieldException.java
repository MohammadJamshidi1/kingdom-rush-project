package org.example.game.Exception;

public class EmptyFieldException extends Exception {

    public EmptyFieldException(){
        super("Empty Field");
    }

    public EmptyFieldException(String message){
        super(message);
    }

}
