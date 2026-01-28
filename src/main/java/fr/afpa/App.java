package fr.afpa;

import java.util.HashSet;
import java.util.Set;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.SceneAntialiasing;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.layout.Pane;
import javafx.scene.Group;
import javafx.scene.PerspectiveCamera;
import javafx.scene.SubScene;
import javafx.scene.shape.Box;
import javafx.scene.shape.Rectangle;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import javafx.animation.AnimationTimer;

/**
 * JavaFX App
 */
public class App extends Application {

    @Override
    public void start(Stage stage) {

        stage.setTitle("Link la bagarre");
        Image spriteJoueur = new Image(getClass().getResourceAsStream("/images/LinkIdle.png"));
        Room room = new Room(1000, 800);
        Pane pane = room.getPane();
        ImageView spriteJoueurMain = new ImageView(spriteJoueur);
        Set<KeyCode> touchesAppuyees = new HashSet<>();

        Rectangle mur1 = new Rectangle(100, 50, Color.BROWN);
        room.addObstacle(mur1);
        mur1.setLayoutX(400);
        mur1.setLayoutY(300);

        Rectangle mur2 = new Rectangle(100, 50, Color.BROWN);
        room.addObstacle(mur2);
        mur2.setLayoutX(35);
        mur2.setLayoutY(100);

        spriteJoueurMain.setFitWidth(32);
        spriteJoueurMain.setFitHeight(32);
        Scene scene = new Scene(pane, 1000, 800);
        room.createBorders();

        scene.setOnKeyPressed(event -> {
            touchesAppuyees.add(event.getCode());
            System.out.println(touchesAppuyees);
        });

        scene.setOnKeyReleased(event -> {
            touchesAppuyees.remove(event.getCode());
            System.out.println(touchesAppuyees);
        });

        pane.getChildren().add(spriteJoueurMain);

        stage.setScene(scene);
        spriteJoueurMain.setLayoutX((1000 - 32) / 2);
        spriteJoueurMain.setLayoutY((800 - 32) / 2);
        stage.show();
        System.out.println(touchesAppuyees);

        long lastTime = 0;

        AnimationTimer timer = new AnimationTimer() {

            @Override

            public void handle(long now) {
                double vitesse = 2;
                int toucheCoordX = 0;
                int toucheCoordY = 0;

                if (touchesAppuyees.contains(KeyCode.Z) && !touchesAppuyees.contains(KeyCode.S)) {
                    {
                        toucheCoordY = -1;
                    }

                } else if (touchesAppuyees.contains(KeyCode.S) && !touchesAppuyees.contains(KeyCode.Z)) {
                    {
                        toucheCoordY = 1;
                    }
                }

                if (touchesAppuyees.contains(KeyCode.Q) && !touchesAppuyees.contains(KeyCode.D)) {
                    {
                        toucheCoordX = -1;
                    }
                } else if (touchesAppuyees.contains(KeyCode.D) && !touchesAppuyees.contains(KeyCode.Q)) {
                    {
                        toucheCoordX = 1;
                    }
                }

                double moveX = toucheCoordX;
                double moveY = toucheCoordY;

                if (toucheCoordX != 0 && toucheCoordY != 0) {
                    moveX = moveX / Math.sqrt(2);
                    moveY = moveY / Math.sqrt(2);
                }

                double nextX = spriteJoueurMain.getLayoutX() + moveX * vitesse;
                double nextY = spriteJoueurMain.getLayoutY() + moveY * vitesse;

                if (!room.isColliding(nextX, spriteJoueurMain.getLayoutY(), spriteJoueurMain.getFitWidth(),
                        spriteJoueurMain.getFitHeight())) {
                    spriteJoueurMain.setLayoutX(nextX);
                }

                if (!room.isColliding(spriteJoueurMain.getLayoutX(), nextY, spriteJoueurMain.getFitWidth(),
                        spriteJoueurMain.getFitHeight())) {
                    spriteJoueurMain.setLayoutY(nextY);
                }
            }
        };
        timer.start();

    };

    public static void main(String[] args) {
        launch(args);
    }

}