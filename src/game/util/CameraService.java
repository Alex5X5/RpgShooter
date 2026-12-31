package game.util;

import com.google.inject.Inject;
import com.google.inject.Singleton;

@Singleton
public class CameraService {
    //top left coordinates
    private Vector3d pos;

    //camera dimensions
    private int screenWidth = 100;
    private int screenHeight = 100;

    //gameWorld boundaries
    private int worldWidth = 100;
    private int worldHeight = 100;

    /**
     * Erstellt eine neue Kamera mit Startposition und Bildschirmgröße.
     * Speichert die linke obere Kameraposition sowie die Breite und Höhe des sichtbaren Bereichs.
     */
    @Inject
    public CameraService() {
        this.pos = new Vector3d(0.0, 0.0, 0.0);
        screenWidth = 500;
        screenHeight = 300;
    }

    public void centerTowards(Vector3d center) {
        //center of player - half view dimension = new position of camera
        Vector3d targetPos = center
                .cpy()
                .sub(new Vector3d(screenWidth, screenHeight, 0.0).scl(0.5));
        //damit die Camera nicht out of bounds schauen kann
        pos.add(targetPos.cpy().sub(pos).scl(0.1));
        if(pos.x < 0)
            pos.x = 0;
        if(pos.y < 0)
            pos.y = 0;
        if(pos.x > worldWidth - screenWidth)
            pos.x = worldWidth - screenWidth;
        if(pos.y > worldHeight - screenHeight)
            pos.y = worldHeight - screenHeight;
    }

    public void setWorldSize(int width, int height) {
        this.worldWidth = width;
        this.worldHeight = height;
    }

    public void setScreenSize(int width, int height) {
        this.screenWidth = width;
        this.screenHeight = height;
    }

    /**
     * Gibt die aktuelle X-Position der Kamera zurück.
     */
    public Vector3d getPos() {
        return pos;
    }

    public int getScreenWidth() {
        return screenWidth;
    }

    public int getScreenHeight() {
        return screenHeight;
    }
}