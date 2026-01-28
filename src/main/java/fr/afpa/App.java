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

        // Joueur
        Image spriteJoueur = new Image(getClass().getResourceAsStream("/images/LinkIdle.png"));
        ImageView spriteJoueurMain = new ImageView(spriteJoueur);
        spriteJoueurMain.setFitWidth(32);
        spriteJoueurMain.setFitHeight(32);

        Set<KeyCode> touchesAppuyees = new HashSet<>();

        // Salle initiale et manager
        Room startingRoom = new Room(1000, 800);
        RoomManager roomManager = new RoomManager(startingRoom);
        Room currentRoom = roomManager.getCurrentRoom();

        // Murs et bordures
        currentRoom.createBorders();

        Rectangle mur1 = new Rectangle(100, 50, Color.BROWN);
        mur1.setLayoutX(400);
        mur1.setLayoutY(300);
        currentRoom.addObstacle(mur1);

        Rectangle mur2 = new Rectangle(100, 50, Color.BROWN);
        mur2.setLayoutX(35);
        mur2.setLayoutY(100);
        currentRoom.addObstacle(mur2);

        // Zone de transition en haut
        double transitionLargeur = 32;
        double transitionHauteur = 5;
        double transitionX = (1000 - transitionLargeur) / 2;
        double transitionY = 5;
        currentRoom.addTransitionZone(transitionX, transitionY, transitionLargeur, transitionHauteur, transitionY,
                transitionY);

        // Ajouter le joueur à la salle
        Pane pane = currentRoom.getPane();
        pane.getChildren().add(spriteJoueurMain);
        spriteJoueurMain.setLayoutX((1000 - 32) / 2);
        spriteJoueurMain.setLayoutY((800 - 32) / 2);

        Scene scene = new Scene(pane, 1000, 800);

        // Input clavier
        scene.setOnKeyPressed(event -> touchesAppuyees.add(event.getCode()));
        scene.setOnKeyReleased(event -> touchesAppuyees.remove(event.getCode()));

        stage.setScene(scene);
        stage.show();

        // AnimationTimer
        new AnimationTimer() {
            @Override
            public void handle(long now) {

                Room currentRoom = roomManager.getCurrentRoom();

                double vitesse = 3;
                double moveX = 0, moveY = 0;

                if (touchesAppuyees.contains(KeyCode.Z) && !touchesAppuyees.contains(KeyCode.S))
                    moveY = -1;
                if (touchesAppuyees.contains(KeyCode.S) && !touchesAppuyees.contains(KeyCode.Z))
                    moveY = 1;
                if (touchesAppuyees.contains(KeyCode.Q) && !touchesAppuyees.contains(KeyCode.D))
                    moveX = -1;
                if (touchesAppuyees.contains(KeyCode.D) && !touchesAppuyees.contains(KeyCode.Q))
                    moveX = 1;

                // Diagonales
                if (moveX != 0 && moveY != 0) {
                    moveX /= Math.sqrt(2);
                    moveY /= Math.sqrt(2);
                }

                double nextX = spriteJoueurMain.getLayoutX() + moveX * vitesse;
                double nextY = spriteJoueurMain.getLayoutY() + moveY * vitesse;

                // Détection collision murs
                if (!currentRoom.isColliding(nextX, spriteJoueurMain.getLayoutY(), spriteJoueurMain.getFitWidth(),
                        spriteJoueurMain.getFitHeight()))
                    spriteJoueurMain.setLayoutX(nextX);

                if (!currentRoom.isColliding(spriteJoueurMain.getLayoutX(), nextY, spriteJoueurMain.getFitWidth(),
                        spriteJoueurMain.getFitHeight()))
                    spriteJoueurMain.setLayoutY(nextY);

                // Détection zones de transition
                for (TransitionZone transition : currentRoom.getTransitions()) {
                    if (spriteJoueurMain.getBoundsInParent().intersects(transition.getBoundsInParent())) {

                        // Créer une nouvelle salle
                        Room newRoom = new Room(1000, 800);
                        newRoom.createBorders();

                        // Exemple : zone de transition vers le bas de la salle suivante
                        newRoom.addTransitionZone(484, 795, 100, 5, 0, 0);

                        roomManager.loadNextRoom(newRoom, spriteJoueurMain);
                        return; // arrêter cette frame
                    }
                }
            }
        }.start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
