package game.gui;

import com.google.inject.Inject;
import game.gui.inputs.services.InputService;
import game.gui.services.RenderService;
import game.logic.services.GameService;
import game.util.CameraService;

import javax.swing.JPanel;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class GamePanel extends JPanel implements MouseListener, MouseMotionListener {

    private static final double UPDATES_PER_SECOND = 100.0;

    private final CameraService cameraService;
    private final GameService gameService;
    private final InputService inputService;
    private RenderService renderService;

    private Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private int width = (int) screenSize.getWidth();
    private int height = (int) screenSize.getHeight();

    @Inject
    public GamePanel(CameraService cameraService, GameService gameService, RenderService renderService, InputService inputService) {
        this.cameraService = cameraService;
        this.gameService = gameService;
        this.renderService = renderService;
        this.inputService = inputService;
        addMouseListener(this);
        addMouseMotionListener(this);
        addKeyListener(inputService);
        setFocusable(true);
        this.grabFocus();
        setPanelSize();

        new Thread(
                () ->{
                    double timePerFrame = 1000000000.0 / UPDATES_PER_SECOND; // 100 mal pro Sekunde
                    long lastFrame = System.nanoTime();
                    long now;
                    while (true) {
                        now = System.nanoTime();
                        if (now - lastFrame >= timePerFrame) {
                            tick();
                            lastFrame = now;
                        }
                    }
                }).start();
    }

    private void tick() {
        gameService.tick();
        repaint();
    }

    private void setPanelSize() {
        Dimension size = new Dimension(1920, 1080);
        setPreferredSize(size);
        cameraService.setScreenSize(size.width, size.height);
    }

    /**
     * Zeichnet jeden Frame neu.
     * Reihenfolge: Map → Entities → Textboxen → SkillTree → Death Screen
     */
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderService.render(g, gameService);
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