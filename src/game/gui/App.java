package game.gui;

import com.google.inject.*;
import com.google.inject.Module;
import game.gui.services.MapRenderService;
import game.gui.services.RenderService;
import game.gui.services.SkillTreeRenderService;
import game.gui.services.TextureService;
import game.logic.map.services.MapLoader;
import game.logic.services.GameService;
import game.logic.services.interfaces.IGameService;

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
                binder.bind(MapLoader.class);
                binder.bind(IGameService.class).to(GameService.class);
                binder.bind(TextureService.class);
                binder.bind(MapRenderService.class);
                binder.bind(SkillTreeRenderService.class);
                binder.bind(RenderService.class);

            }
        });
    }
}
