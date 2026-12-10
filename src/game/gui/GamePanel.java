package game.gui;

import game.gui.services.RenderService;
import game.tools.*;

import javax.swing.JPanel;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class GamePanel extends JPanel implements MouseListener, MouseMotionListener {

    private RenderService renderService;

    private Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private int width = (int) screenSize.getWidth();
    private int height = (int) screenSize.getHeight();

    public GamePanel(RenderService renderService) {
        this.renderService = renderService;
        addMouseListener(this);
        addMouseMotionListener(this);
        setPanelSize();

        new Thread(
                () ->{
                    double timePerFrame = 1000000000.0 / 30; // Nanosekunden pro Frame
                    long lastFrame = System.nanoTime();
                    long now;
                    while (true) {
                        now = System.nanoTime();
                        if (now - lastFrame >= timePerFrame) {
                            repaint();
                            lastFrame = now;
                        }
                    }
                }).start();
    }

    private void setPanelSize() {
        Dimension size = new Dimension(1920, 1080);
        setPreferredSize(size);
    }

    /**
     * Zeichnet jeden Frame neu.
     * Reihenfolge: Map → Entities → Textboxen → SkillTree → Death Screen
     */
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderService.render(g);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        // Respawn-Button geklickt
        //if (showDeathScreen && e.getX() >= width / 2 - 143 / 2 && e.getX() <= width / 2 + 143 / 2
        //        && e.getY() >= height / 2 && e.getY() <= height / 2 + 43) {
        //    game.respawn();
        //}
        // Von-vorne-Button geklickt
        //else if (showDeathScreen && e.getX() >= width / 2 - 330 / 2 && e.getX() <= width / 2 + 330 / 2
        //        && e.getY() >= height * 2 / 3 && e.getY() <= height * 2 / 3 + 43) {
        //    game.startOver();
        //}

        // SkillTree-Ability geklickt
        //for (Skill ability : abilities) {
        //    if (e.getX() >= ability.iconX && e.getX() <= ability.iconX + ability.iconSize
        //            && e.getY() >= ability.iconY && e.getY() <= ability.iconY + ability.iconSize) {
        //        ability.mouseClicked(e);
        //    }
        //}
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        // Maus-Hover für SkillTree-Abilities aktualisieren
        //for (Skill ability : abilities) {
        //    ability.updateMouseHovering(e);
        //}
    }

    @Override public void mousePressed(MouseEvent e) {}
    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
    @Override public void mouseDragged(MouseEvent e) {}
}