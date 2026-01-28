package fr.afpa;

import javafx.scene.layout.Pane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.util.List;

public class MonsterManager {
    private List<Monster> monsters;
    private Pane pane;

    public MonsterManager(List<Monster> monsters, Pane pane) {
        this.monsters = monsters;
        this.pane = pane;
    }

    public void addMonster(Monster monster) {
        monsters.add(monster);
        pane.getChildren().add(monster.getSprite());
    }

    public void removeMonster(Monster monster) {
        monsters.remove(monster);
        pane.getChildren().remove(monster.getSprite());
    }

    public List<Monster> getMonsters() {
        return monsters;
    }

    public void moveMonster(Monster monster, double deltaX, double deltaY) {
        monster.move(deltaX, deltaY);
    }
}
