package game.gui;

import com.google.inject.Inject;
import game.gui.inputs.services.InputService;
import game.gui.services.RenderService;

import javax.swing.JFrame;

public class GameWindow {

    private final JFrame jframe;

    @Inject
    public GameWindow(GamePanel panel) {
        jframe = new JFrame();
        jframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jframe.setResizable(false);
        jframe.setLocationRelativeTo(null);
        jframe.add(panel);
        jframe.pack();
    }

    public void setVisible(boolean visible) {
        jframe.setVisible(true);
    }
}
