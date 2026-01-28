package fr.afpa;

import javafx.scene.layout.Pane;
import java.util.List;

public class ItemManager {
    private List<Item> items;
    private Pane pane;

    public ItemManager(List<Item> items, Pane pane) {
        this.items = items;
        this.pane = pane;
    }

    public void addItem(Item item) {
        items.add(item);
        pane.getChildren().add(item.getSprite());
    }

    public void removeItem(Item item) {
        items.remove(item);
        pane.getChildren().remove(item.getSprite());
    }

    public List<Item> getItems() {
        return items;
    }
}
