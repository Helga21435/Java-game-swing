package game.entities;

import game.engine.GameObject;
import game.entities.snake.Vector2;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Snake extends GameObject {
    private final Color COLOR_HEAD = Color.RED;
    private final Color COLOR_BODY = Color.GREEN;
    private final List<Vector2> coordinates = new ArrayList<>();
    
    public Snake() {
        var head = new Vector2();
        coordinates.add(head);
    }
    
    @Override
    protected void update() {
        this.move(); 
    }
    
    private void move() {
        var coord = coordinates.get(0); // получили координаты
        var x = coord.getX();
        x++;
        coord.setX(x);
        
        
    }
}
