package fr.afpa;

import javafx.scene.image.ImageView;
import javafx.scene.image.Image;

public class Item {
    private ImageView sprite;
    private String name;
    private double x, y;

    public Item(String imagePath, String name, double x, double y) {
        this.sprite = new ImageView(new Image(getClass().getResourceAsStream(imagePath)));
        this.name = name;
        this.x = x;
        this.y = y;
        this.sprite.setLayoutX(x);
        this.sprite.setLayoutY(y);
    }

    public ImageView getSprite() {
        return sprite;
    }

    public String getName() {
        return name;
    }

    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
        this.sprite.setLayoutX(x);
        this.sprite.setLayoutY(y);
    }
}
