package game.gui;

import com.google.inject.*;
import com.google.inject.Module;
import game.gui.services.*;
import game.logic.map.services.*;
import game.logic.services.*;
import game.logic.services.interfaces.*;
import game.util.CameraService;

public class App {

    private final Injector services;

    public App() {
        services = initServices();
    }

    public void start() {
        try {
            GameWindow window = services.getInstance(GameWindow.class);
            window.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static Injector initServices() {
        return Guice.createInjector(new Module() {
            @Override
            public void configure(Binder binder) {
                binder.bind(CameraService.class);
                binder.bind(InputService.class);
                binder.bind(MapLoader.class);
                binder.bind(MovementService.class);
                binder.bind(IGameService.class).to(GameService.class);
                binder.bind(TextureService.class);
                binder.bind(MapRenderService.class);
                binder.bind(SkillTreeRenderService.class);
                binder.bind(RenderService.class);
                binder.bind(GamePanel.class);
            }
        });
    }
}
