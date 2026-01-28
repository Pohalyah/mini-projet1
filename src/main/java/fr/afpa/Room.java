package fr.afpa;

import javafx.scene.layout.Pane;

import java.util.ArrayList;
import java.util.List;
import javafx.scene.shape.Rectangle;

import javafx.scene.Node;

public class Room {
    private Pane pane;

    public Room(int largeur, int hauteur) {
        pane = new Pane();
        pane.setPrefSize(largeur, hauteur);
        pane.setStyle("-fx-background-color: lightgreen;");
    }

    public Pane getPane() {
        return pane;
    }

    public void setPane(Pane pane) {
        this.pane = pane;
    }

    public void addObstacle(Node obstacle) {
        pane.getChildren().add(obstacle);
        obstacles.add(obstacle);
    }

    public void addMonster(Node monster) {
        pane.getChildren().add(monster);
    }

    private List<Node> obstacles = new ArrayList<>();

    public List<Node> getObstacles() {
        return obstacles;
    }

    public void setObstacles(List<Node> obstacles) {
        this.obstacles = obstacles;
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
        Rectangle rectangle1 = new Rectangle(pane.getPrefWidth(), 20);
        rectangle1.setLayoutX(0);
        rectangle1.setLayoutY(0);
        Rectangle rectangle2 = new Rectangle(20, pane.getPrefHeight());
        rectangle2.setLayoutX(0);
        rectangle2.setLayoutY(0);
        Rectangle rectangle3 = new Rectangle(20, 20);
        rectangle3.setLayoutX(pane.getPrefHeight());
        rectangle3.setLayoutY(pane.getPrefWidth());
        Rectangle rectangle4 = new Rectangle(20, 20);
        rectangle4.setLayoutX(pane.getPrefHeight());
        rectangle4.setLayoutY(pane.getPrefWidth());

    }
}
