package fr.afpa;

import java.util.HashSet;
import java.util.Set;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.layout.Pane;
import javafx.scene.Node;
import javafx.stage.Stage;
import javafx.animation.AnimationTimer;

public class App extends Application {

    @Override
    public void start(Stage stage) {

        stage.setTitle("Link la bagarre");

        Image spriteJoueur = new Image(getClass().getResourceAsStream("/images/LinkIdle.png"));
        ImageView spriteJoueurMain = new ImageView(spriteJoueur);
        spriteJoueurMain.setFitWidth(32);
        spriteJoueurMain.setFitHeight(32);

        Set<KeyCode> touchesAppuyees = new HashSet<>();

        Room startingRoom = new Room(1000, 800);
        RoomManager roomManager = new RoomManager(startingRoom);
        Room currentRoom = roomManager.getCurrentRoom();

        currentRoom.createBorders();

        currentRoom.addImageObstacle("/images/mur1.png", 400, 300, 200, 50);

        currentRoom.addImageObstacle("/images/mur1.png", 200, 500, 50, 200);

        double transitionLargeur = 10;
        double transitionHauteur = 150;
        double transitionX = (1000 - transitionLargeur) / 2;
        double transitionY = 1;
        currentRoom.addTransitionZone(transitionX, transitionY, transitionLargeur, transitionHauteur,
                0, 0);

        Pane pane = currentRoom.getPane();
        pane.getChildren().add(spriteJoueurMain);
        spriteJoueurMain.setLayoutX((1000 - 32) / 2);
        spriteJoueurMain.setLayoutY((800 - 32) / 2);

        Scene scene = new Scene(pane, 1000, 800);

        scene.setOnKeyPressed(event -> touchesAppuyees.add(event.getCode()));
        scene.setOnKeyReleased(event -> touchesAppuyees.remove(event.getCode()));

        stage.setScene(scene);
        stage.show();

        new AnimationTimer() {
            @Override
            public void handle(long now) {

                Room currentRoom = roomManager.getCurrentRoom();

                for (Monster monster : currentRoom.getMonsterManager().getMonsters()) {
                    monster.wanderArround(currentRoom);

                    if (monster.isOutOfBounds(currentRoom.getPane().getPrefWidth(),
                            currentRoom.getPane().getPrefHeight())) {
                        monster.move(-monster.getX(), -monster.getY());
                    }

                }

                double vitesse = 5;
                double moveX = 0, moveY = 0;

                if (touchesAppuyees.contains(KeyCode.Z) && !touchesAppuyees.contains(KeyCode.S))
                    moveY = -1;
                if (touchesAppuyees.contains(KeyCode.S) && !touchesAppuyees.contains(KeyCode.Z))
                    moveY = 1;
                if (touchesAppuyees.contains(KeyCode.Q) && !touchesAppuyees.contains(KeyCode.D))
                    moveX = -1;
                if (touchesAppuyees.contains(KeyCode.D) && !touchesAppuyees.contains(KeyCode.Q))
                    moveX = 1;

                if (moveX != 0 && moveY != 0) {
                    moveX /= Math.sqrt(2);
                    moveY /= Math.sqrt(2);
                }

                double nextX = spriteJoueurMain.getLayoutX() + moveX * vitesse;
                double nextY = spriteJoueurMain.getLayoutY() + moveY * vitesse;

                if (!currentRoom.isColliding(nextX, spriteJoueurMain.getLayoutY(), spriteJoueurMain.getFitWidth(),
                        spriteJoueurMain.getFitHeight()))
                    spriteJoueurMain.setLayoutX(nextX);

                if (!currentRoom.isColliding(spriteJoueurMain.getLayoutX(), nextY, spriteJoueurMain.getFitWidth(),
                        spriteJoueurMain.getFitHeight()))
                    spriteJoueurMain.setLayoutY(nextY);

                for (TransitionZone transition : currentRoom.getTransitions()) {
                    if (spriteJoueurMain.getBoundsInParent().intersects(transition.getBoundsInParent())) {

                        Room newRoom = new Room(1000, 800);
                        newRoom.createBorders();

                        roomManager.loadNextRoom(newRoom, spriteJoueurMain);
                        return;
                    }
                }
            }
        }.start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
