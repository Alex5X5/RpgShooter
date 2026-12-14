package game.util;

import com.google.inject.Inject;
import game.logic.entities.Player;

public class CameraService {
    //top left coordinates
    private Vector3d pos;

    //camera dimensions
    private final double viewWidth;
    private final double viewHeight;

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
        viewWidth = 100;
        viewHeight = 100;
    }

    /**
     * Aktualisiert die Kameraposition anhand der aktuellen Spielerposition.
     * Die Kamera bewegt sich weich in Richtung des Spielers und bleibt innerhalb der Weltgrenzen.
     */
    public void update(Player player) {
        //center of player - half view dimension = new position of camera
        Vector3d targetPos = player
                .getPos()
                .cpy()
                .add(new Vector3d(player.getWidth(), player.getHeight(), 0.0).scl(0.5))
                .sub(new Vector3d(viewWidth, viewHeight, 0.0).scl(0.5));

        pos.add(pos.cpy().sub(targetPos)).scl(0.1);
        //damit die Camera nicht out of bounds schauen kann
        if(pos.x < 0)
            pos.x = 0;
        if(pos.y < 0)
            pos.y = 0;
        if(pos.x > worldWidth - viewWidth)
            pos.x = worldWidth - viewWidth;
        if(pos.y > worldHeight - viewHeight)
            pos.y = worldHeight - viewHeight;
    }

    /**
     * Gibt die aktuelle X-Position der Kamera zurück.
     */
    public Vector3d getPos() {
        return pos;
    }
}