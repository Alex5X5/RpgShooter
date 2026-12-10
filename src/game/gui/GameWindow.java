package game.gui;

import com.google.inject.Inject;
import game.gui.GamePanel;
import game.gui.services.RenderService;

import javax.management.remote.JMXConnectorFactory;
import javax.swing.JFrame;

public class GameWindow {

    private final JFrame jframe;

    @Inject
    public GameWindow(RenderService renderService) {
        jframe = new JFrame();
        jframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jframe.setResizable(false);
        jframe.setLocationRelativeTo(null);

        GamePanel panel = new GamePanel(renderService);
        jframe.add(panel);
        jframe.pack();
    }

    public void setVisible(boolean visible) {
        jframe.setVisible(true);
    }
}
