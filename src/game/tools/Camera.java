package game.tools;

import game.logic.entities.Player;

public class Camera {
    //top left coordinates
    private double x, y;

    //camera dimensions
    private final int viewWidth;
    private final int viewHeight;

    //gameWorld boundaries
    private int worldWidth = 100;
    private int worldHeight = 100;

    /**
     * Erstellt eine neue Kamera mit Startposition und Bildschirmgröße.
     * Speichert die linke obere Kameraposition sowie die Breite und Höhe des sichtbaren Bereichs.
     */
    public Camera(double startX, double startY, int screenWidth, int screenHeight) {
        this.x = startX;
        this.y = startY;
        viewWidth = screenWidth;
        viewHeight = screenHeight;
    }

    /**
     * Aktualisiert die Kameraposition anhand der aktuellen Spielerposition.
     * Die Kamera bewegt sich weich in Richtung des Spielers und bleibt innerhalb der Weltgrenzen.
     */
    public void update(Player player) {
        //center of player - half view width = new x position of camera, same for y
        double targetX = (player.getX() + (double) player.getWidth() / 2) - (double) viewWidth / 2;
        double targetY = (player.getY() + (double) player.getHeight() / 2) - (double) viewHeight / 2;

        //wird 10% in Richtung des Spielers pro Tick bewegt
        x += (targetX - x) * 0.1f;
        y += (targetY - y) * 0.1f;

        //damit die Camera nicht out of bounds schauen kann
        if(x < 0) x = 0;
        if(y < 0) y = 0;
        if(x > worldWidth - viewWidth) x = worldWidth - viewWidth;
        if(y > worldHeight - viewHeight) y = worldHeight - viewHeight;
    }

    /**
     * Gibt die aktuelle X-Position der Kamera zurück.
     */
    public double getX() {return x;}

    /**
     * Setzt die X-Position der Kamera.
     */
    public void setX(double x) {this.x = x;}

    /**
     * Gibt die aktuelle Y-Position der Kamera zurück.
     */
    public double getY() {return y;}

    /**
     * Setzt die Y-Position der Kamera.
     */
    public void setY(double y) {this.y = y;}
}