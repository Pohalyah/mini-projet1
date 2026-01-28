package fr.afpa;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.Node;

import java.util.ArrayList;
import java.util.List;

public class Room {

    private Pane pane;
    private int largeur;
    private int hauteur;

    private List<Node> obstacles = new ArrayList<>();
    private List<TransitionZone> transitions = new ArrayList<>();

    public Room(int largeur, int hauteur) {
        this.largeur = largeur;
        this.hauteur = hauteur;
        pane = new Pane();
        pane.setPrefSize(largeur, hauteur);
        pane.setStyle("-fx-background-color: lightgreen;");
    }

    public Pane getPane() {
        return pane;
    }

    public List<Node> getObstacles() {
        return obstacles;
    }

    public List<TransitionZone> getTransitions() {
        return transitions;
    }

    public void addObstacle(Node obstacle) {
        pane.getChildren().add(obstacle);
        obstacles.add(obstacle);
    }

    public void addTransitionZone(double xTransition, double yTransition, double largeurTransition,
            double hauteurTransition, double moveX, double moveY) {

        Rectangle transitionRect = new Rectangle(xTransition, yTransition, largeurTransition, hauteurTransition);
        transitionRect.setFill(Color.BLACK);
        transitions
                .add(new TransitionZone(xTransition, yTransition, largeurTransition, hauteurTransition, moveX, moveY));
        pane.getChildren().add(transitionRect);
    }

    public boolean isColliding(double x, double y, double largeur, double hauteur) {
        Rectangle futureBounds = new Rectangle(x, y, largeur, hauteur);
        for (Node obstacle : obstacles) {
            if (futureBounds.getBoundsInParent().intersects(obstacle.getBoundsInParent()))
                return true;
        }
        return false;
    }

    public void createBorders() {
        double thicknessWall = 5;

        // Haut
        Rectangle rectangle1 = new Rectangle(pane.getPrefWidth(), thicknessWall);
        rectangle1.setLayoutX(0);
        rectangle1.setLayoutY(0);
        addObstacle(rectangle1);

        // Gauche
        Rectangle rectangle2 = new Rectangle(thicknessWall, pane.getPrefHeight());
        rectangle2.setLayoutX(0);
        rectangle2.setLayoutY(0);
        addObstacle(rectangle2);

        // Bas
        Rectangle rectangle3 = new Rectangle(pane.getPrefWidth(), thicknessWall);
        rectangle3.setLayoutX(0);
        rectangle3.setLayoutY(pane.getPrefHeight() - thicknessWall);
        addObstacle(rectangle3);

        // Droite
        Rectangle rectangle4 = new Rectangle(thicknessWall, pane.getPrefHeight());
        rectangle4.setLayoutX(pane.getPrefWidth() - thicknessWall);
        rectangle4.setLayoutY(0);
        addObstacle(rectangle4);
    }
}
