package org.example.game.Database;

import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.LocalDateTime;

public class Database {
    private static Database database ;
    private SQLConnection sqlConnection ;
    public static Database getDatabase() {
        if (database == null){
            database = new Database();
        }
        return database;
    }
    private Database(){
        this.sqlConnection = new SQLConnection();
    }

    public void addNewUser(String username , String password , int level , int gems){
        String command = String.format("INSERT INTO players (Username , Password , Level , Gems) VALUES ('%s' , '%s' , %s , %s)" , username , password , level , gems);
        sqlConnection.SQLExecute(command);
    }

    public ResultSet getUserID(String username){
        String command = String.format("SELECT ID FROM players WHERE Username = '%s'" , username);
        return sqlConnection.SQlExecuteQuery(command);
    }
    public ResultSet getUserPassword(String username){
        String command = String.format("SELECT Password FROM players WHERE Username = '%s'" , username);
        return sqlConnection.SQlExecuteQuery(command);
    }

    public ResultSet getUserInformation(String username){
        String command = String.format("SELECT players.ID , Level , Gems FROM players WHERE Username = '%s'" , username);
        return sqlConnection.SQlExecuteQuery(command);
    }
    public ResultSet getUserBagPack(int ID){
        String command = String.format("SELECT Spell , SpellCount FROM bagpacks WHERE BagPackID = %s" , ID);
        return sqlConnection.SQlExecuteQuery(command);
    }

    public void updateUserInfo(String username , String password , String playerUsername){
        String command = String.format("UPDATE players SET Username = '%s' , Password = '%s' WHERE Username = '%s'" , username , password , playerUsername);
        sqlConnection.SQLExecute(command);
    }

    public void addSpellToBagPack(int bagPackID , String spellName , int spellCount){
        String command = String.format("INSERT INTO bagpacks (BagPackID , Spell , SpellCount) VALUES (%s , '%s' , %s)" , bagPackID , spellName , spellCount);
        sqlConnection.SQLExecute(command);
    }

    public void updateUserBagPack(int spellCount , String spellName , int ID){
        String command = String.format("UPDATE bagpacks SET SpellCount = %s WHERE Spell = '%s' AND BagPackID = %s" , spellCount , spellName , ID);
        sqlConnection.SQLExecute(command);
    }

    public void updateUserGems(int gems , int ID){
        String command = String.format("UPDATE players SET Gems = %s WHERE ID = %s" , gems , ID);
        sqlConnection.SQLExecute(command);
    }

    public void win(int gems , int level , int ID){
        String command = String.format("UPDATE players SET Gems = %s , Level = %s WHERE ID = %s" , gems , level , ID);
        sqlConnection.SQLExecute(command);
    }
}