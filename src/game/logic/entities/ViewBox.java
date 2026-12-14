package game.logic.entities;

import game.util.Vector3d;

public class ViewBox extends Entity {
    public ViewBox(double x, double y, int height, int width) {
        super(new Vector3d(x, y, 0.0), width, height);
    }
}