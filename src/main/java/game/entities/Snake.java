package game.entities;

import game.engine.GameObject;
import game.engine.GridRenderer;
import game.engine.Scene;
import game.engine.Vector2;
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
    
    @Override
    protected void render(GridRenderer renderer) {
        var coord= coordinates.get(0);
        var x = coord.getX();
        var y = coord.getY();
        renderer.setCellColor(x, y, COLOR_HEAD);
    }
    
    private void move() {
        var coord = coordinates.get(0); // получили координаты
        var x = coord.getX();
        if (coord.getX() >= Scene.getSizeByX() - 1) {
            x = 0;
        } else {
            x++;
        }
        if (coord.getY() > Scene.getSizeByY() ) {
            var y = 0;
            coord.setY(y);
        }
        coord.setX(x);
    }
}
