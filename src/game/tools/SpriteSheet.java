package game.tools;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.awt.image.RasterFormatException;
import java.io.IOException;
import java.io.File;


public class SpriteSheet {

    private BufferedImage sheet;  // das gesamte Spritesheet-Bild
    private int frameWidth = 0;       // Breite eines einzelnen Frames in Pixeln
    private int frameHeight = 0;      // Höhe eines einzelnen Frames in Pixeln

    /**
     * Erstellt ein neues SpriteSheet aus einem Dateipfad.
     * Lädt das Bild aus der angegebenen Datei und speichert die Breite und Höhe eines einzelnen Frames.
     */
    public SpriteSheet(String path) {
        this(path, 1, 1);
    }

    public SpriteSheet(String path, int frameWidth, int frameHeight) {
        this(LoadImage(path), frameWidth, frameHeight);
    }

    /**
     * Erstellt ein neues SpriteSheet aus einem bereits geladenen BufferedImage.
     * Setzt die Frame-Größe auf 1, da bei dieser Variante keine feste Frame-Größe übergeben wird.
     */
    public SpriteSheet(BufferedImage sheet) {
        this(sheet, 1, 1);
    }

    /**
     * Erstellt ein neues SpriteSheet aus einem Dateipfad.
     * Lädt das Bild aus der angegebenen Datei und speichert die Breite und Höhe eines einzelnen Frames.
     */
    public SpriteSheet(BufferedImage sheet, int frameWidth, int frameHeight) {
        this.sheet = sheet;
        this.frameWidth = frameWidth;
        this.frameHeight = frameHeight;
    }

    private static BufferedImage LoadImage(String path) {
        File file = new File(path);
        try {
            BufferedImage sheet = ImageIO.read(file);
            return sheet;
        } catch (IOException e){
            e.printStackTrace();
            return null;
        }

        //if (sheet == null) {
        //    throw new IOException("ImageIO konnte das Bild nicht lesen: " + path);
        //}

        //return sheet;
    }


    /**
     * Gibt einen Bildausschnitt anhand direkter Pixelkoordinaten und Größe zurück.
     */
    public BufferedImage getFrame(int x, int y, int width, int height) {
        return sheet.getSubimage(x, y, width, height);
    }

    /**
     * Gibt einen Frame anhand von Zeile und Spalte zurück.
     * Die genaue Position wird mithilfe der gespeicherten Frame-Breite und Frame-Höhe berechnet.
     */
    public BufferedImage getFrame(int row, int col) {
        return sheet.getSubimage(
                col * frameWidth,
                row * frameHeight,
                frameWidth,
                frameHeight
        );
    }

    /**
     * Gibt einen beliebigen Sprite-Ausschnitt anhand direkter Pixelkoordinaten und Größe zurück.
     */
    public BufferedImage getSprite(int x, int y, int width, int height) {
        return sheet.getSubimage(x, y, width, height);
    }

    /**
     * Gibt einen horizontal gespiegelten Frame anhand von Zeile und Spalte zurück.
     * Erst wird der normale Frame ausgelesen und danach in ein neues Bild gespiegelt gezeichnet.
     */
    public BufferedImage getFrameMirrored(int row, int col) {
        BufferedImage frame = getFrame(row, col);
        BufferedImage mirrored = new BufferedImage(frameWidth, frameHeight, frame.getType());
        java.awt.Graphics2D g = mirrored.createGraphics();
        g.drawImage(frame, frameWidth, 0, -frameWidth, frameHeight, null);
        g.dispose();
        return mirrored;
    }

    public BufferedImage[][] toTextures(int rows, int columns) {
        BufferedImage[][] textures = new BufferedImage[rows][columns];
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < columns; col++) {
                textures[row][col] = getFrame(frameWidth * col, frameHeight * row, frameWidth, frameHeight);
            }
        }
        return textures;
    }
}