package fr.afpa;

import javafx.scene.Scene;
import javafx.scene.image.ImageView;

public class RoomManager {

    private Room currentRoom;

    public RoomManager(Room startingRoom) {
        this.currentRoom = startingRoom;
    }

    public Room getCurrentRoom() {
        return currentRoom;
    }

    public void loadNextRoom(Room newRoom, ImageView joueur) {
        currentRoom = newRoom;

        Scene scene = joueur.getScene();
        scene.setRoot(newRoom.getPane());

        newRoom.getPane().getChildren().add(joueur);

        joueur.setLayoutX((newRoom.getPane().getPrefWidth() - joueur.getFitWidth()) / 2);
        joueur.setLayoutY(newRoom.getPane().getPrefHeight() - joueur.getFitHeight() - 10);
    }
}
