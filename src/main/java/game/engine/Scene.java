package game.engine;

import game.entities.InitialField;
import game.entities.Player;
import game.entities.Mouse;
import game.entities.Snake;
import java.awt.*;
import java.util.LinkedList;
import java.util.List;

public class Scene {
    private final List<GameObject> gameObjects = new LinkedList<GameObject>();
    private final GridRenderer renderer;
    
    // rows
    private static int sizeByX;
    // calls
    private static int sizeByY;
    
    public static int getSizeByX() {
        return sizeByX;
    }
    
    public static int getSizeByY() {
        return sizeByY;
    }
    
    public Scene(GridRenderer renderer) {
        this.renderer = renderer;
        
        sizeByX = renderer.getCols();
        sizeByY = renderer.getRows();
    }
    
    public void addGameObjects() {
        var snake = new Snake();
        gameObjects.add(snake);
      /*  var mouse = new Mouse();
        var player = new Player(
            renderer.getRows() / 2,
            renderer.getCols() / 2,
            Color.RED,
            renderer.getRows(),
            renderer.getCols()
        );
        var initialField = new InitialField(renderer.getRows(), renderer.getCols());
        
        gameObjects.add(initialField);
        gameObjects.add(mouse);
        gameObjects.add(player);*/
        
    }
    
    public void awake() {
        gameObjects.forEach(obj -> {
            obj.awake();
        });
    }
    
    public void update() {
        gameObjects.forEach(obj -> {
            obj.update();
        });
    }
    
    public void render() {
        renderer.clear();
        gameObjects.forEach(obj -> {
            obj.render(renderer);
        });
        renderer.render();
    }
}
