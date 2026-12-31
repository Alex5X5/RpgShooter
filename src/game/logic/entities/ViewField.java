package game.logic.entities;

import game.util.Hitbox;
import game.util.Vector3d;

public class ViewField {

    private final Hitbox hitbox;

    public ViewField(Vector3d pos, double width, double height) {
        hitbox = new Hitbox(pos, width, height);
        setPosCenteredArround(pos);
    }

    public void setPos(Vector3d pos) {
        this.hitbox.setPos(pos);
    }

    public void setPosCenteredArround(Vector3d pos) {
        setPos(pos.cpy().add(hitbox.getWidth()/2, hitbox.getHeight()/2, 0.0));
    }

    public boolean doesSee(Hitbox entity) {
        return hitbox.intersects(entity);
    }
}
