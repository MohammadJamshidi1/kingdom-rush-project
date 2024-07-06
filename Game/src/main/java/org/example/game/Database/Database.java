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

    public void addNewUser(String name , String username , String password){
        String command = String.format("INSERT INTO users (Username , Name , Password) VALUES ('%s' , '%s' , '%s')" , username , name , password);
        sqlConnection.SQLExecute(command);
    }
    public ResultSet getUserPassword(String username){
        String command = String.format("SELECT Password FROM users WHERE Username = '%s'" , username);
        return sqlConnection.SQlExecuteQuery(command);
    }
    public void clearHistory(String user,String user1){
        String command = String.format("DELETE FROM Messages WHERE (Sender = '%s' AND Receiver = '%s') OR (Sender = '%s' AND Receiver = '%s')",user,user1,user1,user);
        this.sqlConnection.SQLExecute(command);
    }
    public ResultSet searchByUsername(String user){
        String command = String.format("SELECT Text FROM Messages WHERE (Sender = '%s' AND Receiver = 'chatroom') ORDER BY time",user);
        return this.sqlConnection.SQlExecuteQuery(command);
    }
    public ResultSet loadMessagePV(String user, String user1){
        String command = String.format("SELECT Sender , Text FROM Messages WHERE (sender = '%s' AND receiver = '%s') OR (sender = '%s' AND receiver = '%s') ORDER BY Time",user,user1,user1,user);
        return this.sqlConnection.SQlExecuteQuery(command);
    }
    public ResultSet loadMessageRoom(){
        String command = String.format("SELECT Sender, Text FROM Messages WHERE receiver = 'chatroom' ORDER BY Time");
        return this.sqlConnection.SQlExecuteQuery(command);
    }
    public void newMessage(String sender ,String receiver ,String text){
        Timestamp timestamp = Timestamp.valueOf(LocalDateTime.now());
        String command = String.format("INSERT INTO messages (Sender,Receiver,Text,Time) VALUES ('%s','%s','%s','%s')",sender,receiver,text,timestamp);
        this.sqlConnection.SQLExecute(command);
    }
    public ResultSet searchByTime(String timeStart,String timeFinish){
        String command = String.format("SELECT Sender , Text FROM Messages WHERE (Receiver = 'chatroom') AND (Time BETWEEN '%s' AND '%s') ORDER BY Time",timeStart,timeFinish);
        return this.sqlConnection.SQlExecuteQuery(command);

    }

    public ResultSet getAllUsers(){
        String command = "SELECT Username FROM users";
        return this.sqlConnection.SQlExecuteQuery(command);
    }
}