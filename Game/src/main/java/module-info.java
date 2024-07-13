module org.example.game {
    requires javafx.controls;
    requires javafx.fxml;
    requires static lombok;
    requires java.sql;
    requires javafx.media;


    opens org.example.game to javafx.fxml;
    exports org.example.game;
    exports org.example.game.View;
    opens org.example.game.View to javafx.fxml;
}