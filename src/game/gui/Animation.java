package game.gui;

import java.awt.image.BufferedImage;

/**
 * Verwaltet eine Frame-basierte Sprite-Animation.
 * Unterstützt loopende und einmalige Animationen.
 */
public class Animation {

    private final int frameCount;
    private final int frameSpeed; // Ticks pro Frame (niedriger = schneller)

    private final boolean loop; // ob die Animation wiederholt wird
    
    private int currentFrame = 0; // Index des aktuellen Frames
    private int frameTimer = 0; // zählt Ticks seit letztem Frame-Wechsel

    private boolean finished = false; // ob eine einmalige Animation abgeschlossen ist

    /**
     * Erstellt eine neue Animation.
     *
     * @param frameSpeed Ticks pro Frame
     * @param loop       true = wiederholen, false = einmalig abspielen
     */
    public Animation(int frameSpeed, int frameCount, boolean loop) {
        this.frameSpeed = frameSpeed;
        this.frameCount = frameCount;
        this.loop = loop;
    }

    /**
     * Aktualisiert die Animation um einen Tick.
     * Bei einmaliger Animation wird nach dem letzten Frame gestoppt.
     */
    public void update() {
        if (finished)
            return; // einmalige Animation bereits abgeschlossen
        frameTimer++;
        if (frameTimer >= frameSpeed) {
            frameTimer = 0;
            if (currentFrame < frameCount - 1) {
                currentFrame++; // nächsten Frame laden
            } else {
                if (loop) {
                    currentFrame = 0; // zurück zum ersten Frame
                } else {
                    finished = true;  // Animation beenden
                }
            }
        }
    }

    public void reset() {
        currentFrame = 0;
        finished = false;
    }

    /** @return true wenn eine einmalige Animation den letzten Frame erreicht hat */
    public boolean isFinished() {
        return finished;
    }

    /** @return der aktuell angezeigte Frame */
    public int getCurrentFrame() {
        return currentFrame;
    }
}