package fr.afpa;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.Node;
import javafx.scene.image.ImageView;
import javafx.scene.image.Image;

import java.util.ArrayList;
import java.util.List;

public class Room {

    private Pane pane;
    private int largeur;
    private int hauteur;

    private MonsterManager monsterManager;
    private ItemManager itemManager;

    private List<Node> obstacles = new ArrayList<>();
    private List<TransitionZone> transitions = new ArrayList<>();

    public Room(int largeur, int hauteur) {
        this.largeur = largeur;
        this.hauteur = hauteur;
        pane = new Pane();
        pane.setPrefSize(largeur, hauteur);
        pane.setStyle("-fx-background-color: lightgreen;");

        this.monsterManager = new MonsterManager(new ArrayList<>(), pane);
        this.itemManager = new ItemManager(new ArrayList<>(), pane);

        this.addDefaultMonsters();
    }

    public void addImageObstacle(String imagePath, double x, double y, double width, double height) {
        ImageView imageObstacle = new ImageView(new Image(getClass().getResourceAsStream(imagePath)));
        imageObstacle.setFitWidth(width);
        imageObstacle.setFitHeight(height);
        imageObstacle.setLayoutX(x);
        imageObstacle.setLayoutY(y);
        addObstacle(imageObstacle);
    }

    public MonsterManager getMonsterManager() {
        return monsterManager;
    }

    public ItemManager getItemManager() {
        return itemManager;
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

        TransitionZone transition = new TransitionZone(xTransition, yTransition, largeurTransition, hauteurTransition,
                moveX, moveY);
        transition.setFill(Color.BLACK);
        transitions.add(transition);
        pane.getChildren().add(transition);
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

        Rectangle rectangle1 = new Rectangle(pane.getPrefWidth(), thicknessWall);
        rectangle1.setLayoutX(0);
        rectangle1.setLayoutY(0);
        addObstacle(rectangle1);

        Rectangle rectangle2 = new Rectangle(thicknessWall, pane.getPrefHeight());
        rectangle2.setLayoutX(0);
        rectangle2.setLayoutY(0);
        addObstacle(rectangle2);

        Rectangle rectangle3 = new Rectangle(pane.getPrefWidth(), thicknessWall);
        rectangle3.setLayoutX(0);
        rectangle3.setLayoutY(pane.getPrefHeight() - thicknessWall);
        addObstacle(rectangle3);

        Rectangle rectangle4 = new Rectangle(thicknessWall, pane.getPrefHeight());
        rectangle4.setLayoutX(pane.getPrefWidth() - thicknessWall);
        rectangle4.setLayoutY(0);
        addObstacle(rectangle4);
    }

    private void addDefaultMonsters() {
        Monster monster1 = new Monster("Petit Fantôme", "/images/petitfantome1.png", 100, 32, 100);
        Monster monster2 = new Monster("Petit Fantôme", "/images/petitfantome1.png", 100, 500, 300);
        Monster monster3 = new Monster("Petit Fantôme", "/images/petitfantome1.png", 100, 805, 600);
        Monster monster4 = new Monster("Petit Fantôme", "/images/petitfantome1.png", 100, 920, 35);
        this.monsterManager.addMonster(monster1);
        this.monsterManager.addMonster(monster2);
        this.monsterManager.addMonster(monster3);
        this.monsterManager.addMonster(monster4);
    }
}
