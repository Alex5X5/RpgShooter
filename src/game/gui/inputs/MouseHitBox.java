package game.gui.inputs;

import java.awt.event.MouseEvent;

public class MouseHitBox {
    private final int x, y, width, height;
    private final Runnable onClick, onStartHover, onEndHover;

    private boolean wasInside = false;


    public MouseHitBox(int x, int y, int width, int height, Runnable onClick, Runnable onStartHover, Runnable onEndHover) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.onClick = onClick;
        this.onStartHover = onStartHover;
        this.onEndHover = onEndHover;
    }

    private boolean containsPointer(MouseEvent e) {
        int mouseX = e.getX();
        int mouseY = e.getY();

        if (mouseX < x)
            return false;
        if (mouseX > x + width)
            return false;
        if (mouseY < y)
            return false;
        if (mouseY > y + height)
            return false;

        return true;
    }

    public void onMouseClicked(MouseEvent e) {
        if(containsPointer(e))
            onClick.run();
    }

    public void onMouseMoved(MouseEvent e) {
        if (containsPointer(e)){
            if (!wasInside) {
                wasInside = true;
                onStartHover.run();
            }
        } else {
            if (wasInside) {
                wasInside = false;
                onEndHover.run();
            }
        }

    }
}
