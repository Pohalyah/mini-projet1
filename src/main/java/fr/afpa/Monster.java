package fr.afpa;

import javafx.animation.PauseTransition;
import java.util.Random;
import javafx.scene.image.ImageView;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class Monster {
    private String name;
    private ImageView sprite;
    private int health;
    private double x, y;
    private double speed;
    private Random random;

    public Monster(String name, String imagePath, int health, double x, double y) {
        this.name = name;
        this.sprite = new ImageView(new Image(getClass().getResourceAsStream(imagePath)));
        this.health = health;
        this.random = new Random();
        this.speed = 1.0;
        this.x = x;
        this.y = y;
        this.sprite.setFitHeight(32); // taille par défaut
        this.sprite.setFitWidth(32);

        this.sprite.setLayoutX(x); // position du sprite
        this.sprite.setLayoutY(y);
    }

    public ImageView getSprite() {
        return sprite;
    }

    public double getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void move(double deltaX, double deltaY) {
        this.x += deltaX;
        this.y += deltaY;
        this.sprite.setLayoutX(x);
        this.sprite.setLayoutY(y);
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public String getName() {
        return name;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    private int movementCounter = 0;
    private int directionDuration = 60; // Change direction toutes les 60 frames (1 seconde)
    private int currentDirection = 0;

    public void wanderArround(Room room) {
        movementCounter++;

        // Change de direction toutes les 60 frames
        if (movementCounter >= directionDuration) {
            currentDirection = random.nextInt(4);
            movementCounter = 0;
            directionDuration = random.nextInt(60) + 30;
        }

        double deltaX = 0;
        double deltaY = 0;

        switch (currentDirection) {
            case 0:
                deltaX = speed;
                break;
            case 1:
                deltaX = -speed;
                break;
            case 2:
                deltaY = speed;
                break;
            case 3:
                deltaY = -speed;
                break;
        }

        double nextX = x + deltaX;
        double nextY = y + deltaY;

        if (!room.isColliding(nextX, nextY, sprite.getFitWidth(), sprite.getFitHeight())) {
            move(deltaX, deltaY);
        } else {
            currentDirection = random.nextInt(4); // Change direction si mur
        }
    }

    public boolean isOutOfBounds(double roomWidth, double roomHeight) {
        return x < 0 || y < 0 || x > roomWidth - sprite.getFitWidth() || y > roomHeight - sprite.getFitHeight();
    }

}
