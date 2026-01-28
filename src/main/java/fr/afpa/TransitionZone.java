package fr.afpa;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class TransitionZone extends Rectangle {
    private double moveX;
    private double moveY;

    public TransitionZone(double x, double y, double hauteur, double largeur, double moveX, double moveY) {
        super(x, y, largeur, hauteur);
        this.moveX = moveX;
        this.moveY = moveY;
    }

    public double getMoveX() {
        return moveX;
    }

    public double getMoveY() {
        return moveY;
    }

}
