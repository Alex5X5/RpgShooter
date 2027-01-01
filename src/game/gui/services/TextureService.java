package game.gui.services;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import game.util.Direction;
import game.logic.map.Tile;
import game.util.SpriteSheet;
import game.util.services.PathService;

import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;

@Singleton
public class TextureService {

    public static final int TILE_TEXTURE_WIDTH = 16;
    public static final int TILE_TEXTURE_HEIGHT = 16;
    public static final int TILE_IMAGE_WIDTH = Tile.WIDTH;
    public static final int TILE_IMAGE_HEIGHT = Tile.HEIGHT;

    public static final int SKILL_NODE_TEXTURE_WIDTH = 512;
    public static final int SKILL_NODE_TEXTURE_HEIGHT = 512;
    public static final int SKILL_NODE_IMAGE_WIDTH = 75;
    public static final int SKILL_NODE_IMAGE_HEIGHT = 75;

    public static final int PLAYER_TEXTURE_WIDTH = 64;
    public static final int PLAYER_TEXTURE_HEIGHT = 64;
    public static final int PLAYER_IMAGE_WIDTH = 160;
    public static final int PLAYER_IMAGE_HEIGHT = 160;

    public static final int ENEMY_TEXTURE_WIDTH = 161;
    public static final int ENEMY_TEXTURE_HEIGHT = 161;
    public static final int ENEMY_IMAGE_WIDTH = 161;
    public static final int ENEMY_IMAGE_HEIGHT = 161;

    public Map<Integer, BufferedImage> tileTextures;
    public Map<String, BufferedImage> skillTextures;

    public Map<Direction, Map<String, BufferedImage[]>> playerMoveTextures;
    public Map<Direction, Map<String, BufferedImage[]>> playerAttackTextures;

    public Map<Direction, BufferedImage[]> meeleEnemyMoveTextures;
    public Map<Direction, BufferedImage[]> meeleEnemyAttackTextures;
    public Map<Direction, BufferedImage[]> meeleEnemyIdleTextures;

    public Map<Direction, BufferedImage[]> exposionEnemyAttackTextures;
    public Map<Direction, BufferedImage[]> exposionEnemyIdleTextures;

    public Map<Direction, BufferedImage[]> rangedEnemyMoveTextures;
    public Map<Direction, BufferedImage[]> rangedEnemyAttackTextures;
    public Map<Direction, BufferedImage[]> rangedEnemyIdleTextures;

    @Inject
    public TextureService() {
        loadTileTextures();
        loadSkillTextures();
        loadPlayerTextures();
        loadEnemyTextures();
    }

    private void loadTileTextures() {
        final int textureCount = 12;
        SpriteSheet ss = new SpriteSheet("pipeWallSpriteSheet.png", TILE_TEXTURE_WIDTH, TILE_TEXTURE_HEIGHT);
        BufferedImage[][] subImages = ss.toTextures(1, textureCount);
        Map<Integer, BufferedImage> textures = new HashMap<>();
        for(int i=0; i<textureCount; i++){
            textures.put(i, subImages[0][i]);
        }
        tileTextures = textures;
    }

    private void loadSkillTextures() {
        final int textureCount = 13;
        SpriteSheet ss = new SpriteSheet("AbilitySpritesheet.png", SKILL_NODE_TEXTURE_WIDTH, SKILL_NODE_TEXTURE_HEIGHT);
        BufferedImage[][] subImages = ss.toTextures(1, textureCount);
        String[] skillIds = {"damage1", "damage2", "crit1", "crit2", "heal", "defense1", "defense2", "parry", "lifesteal", "earthquake", "speed" ,"dash", "poison" };
        Map<String, BufferedImage> textures = new HashMap<>();
        for(int i=0; i<textureCount; i++){
            textures.put(skillIds[i], subImages[0][i]);
        }
        skillTextures = textures;
    }

    private void loadPlayerTextures() {
        final int framesPerAnimation = 3;
        playerMoveTextures = new HashMap<>();
        playerAttackTextures = new HashMap<>();
        SpriteSheet ss = new SpriteSheet("playerCrawler2.png", PLAYER_TEXTURE_WIDTH, PLAYER_TEXTURE_HEIGHT);
        Direction[] directions = {Direction.Right, Direction.Left, Direction.Down, Direction.Up};
        String[] weaponIds = {"startersword", "ironsword", "gun", "rifle", "minigun", "shotgun"};
        BufferedImage[][] subImages = ss.toTextures(weaponIds.length * 2, directions.length * framesPerAnimation);
        for (int directionIndex = 0; directionIndex<directions.length; directionIndex ++) {
            Direction direction = directions[directionIndex];
            playerMoveTextures.put(direction, new HashMap<>());
            playerAttackTextures.put(direction, new HashMap<>());
            for (int weaponIndex = 0; weaponIndex<weaponIds.length; weaponIndex ++){
                String weapon = weaponIds[weaponIndex];
                playerMoveTextures.get(direction).put(weapon, new BufferedImage[framesPerAnimation]);
                playerAttackTextures.get(direction).put(weapon, new BufferedImage[framesPerAnimation]);
                for (int frameIndex = 0; frameIndex<framesPerAnimation; frameIndex ++) {
                    int row = weaponIndex * 2;
                    int col = directionIndex * framesPerAnimation + frameIndex;
                    playerAttackTextures.get(direction).get(weapon)[frameIndex] = subImages[row][col];
                    playerMoveTextures.get(direction).get(weapon)[frameIndex] = subImages[row+1][col];
                }
            }
        }
    }

    private void loadEnemyTextures() {
        meeleEnemyMoveTextures = new HashMap<>();
        loadEnemyMoveTextures("meleeenemy.png", meeleEnemyMoveTextures, ENEMY_TEXTURE_WIDTH, ENEMY_TEXTURE_HEIGHT);
        meeleEnemyAttackTextures = new HashMap<>();
        loadEnemyAttackTextures("meleeenemy.png", meeleEnemyAttackTextures, ENEMY_TEXTURE_WIDTH, ENEMY_TEXTURE_HEIGHT);
        meeleEnemyIdleTextures = new HashMap<>();
        loadEnemyIdleTextures("meleeenemy.png", meeleEnemyIdleTextures, ENEMY_TEXTURE_WIDTH, ENEMY_TEXTURE_HEIGHT);

        rangedEnemyMoveTextures = new HashMap<>();
        loadEnemyMoveTextures("gegnerranged.png", rangedEnemyMoveTextures, ENEMY_TEXTURE_WIDTH, ENEMY_TEXTURE_HEIGHT);
        rangedEnemyAttackTextures = new HashMap<>();
        loadEnemyAttackTextures("gegnerranged.png", rangedEnemyAttackTextures, ENEMY_TEXTURE_WIDTH, ENEMY_TEXTURE_HEIGHT);
        rangedEnemyIdleTextures = new HashMap<>();
        loadEnemyIdleTextures("gegnerranged.png", rangedEnemyIdleTextures, ENEMY_TEXTURE_WIDTH, ENEMY_TEXTURE_HEIGHT);

        exposionEnemyAttackTextures = new HashMap<>();
        loadEnemyAttackTextures("gegnerexplosive2.png", exposionEnemyAttackTextures, ENEMY_TEXTURE_WIDTH, ENEMY_TEXTURE_HEIGHT);
        exposionEnemyIdleTextures = new HashMap<>();
        loadEnemyIdleTextures("gegnerexplosive2.png", exposionEnemyIdleTextures, ENEMY_TEXTURE_WIDTH, ENEMY_TEXTURE_HEIGHT);
    }

    private void loadEnemyMoveTextures(String path, Map<Direction, BufferedImage[]> textures, int textureWidth, int textureHeight) {
        final int framesPerAnimation = 4;
        SpriteSheet ss = new SpriteSheet(path, textureWidth, textureHeight);
        textures.put(Direction.Right, new BufferedImage[] { ss.getFrame(0, 0), ss.getFrame(0, 1), ss.getFrame(0, 2), ss.getFrame(0, 3) });
        textures.put(Direction.Left, new BufferedImage[] { ss.getFrameMirrored(0, 0), ss.getFrameMirrored(0, 1), ss.getFrameMirrored(0, 2), ss.getFrameMirrored(0, 3) });
        textures.put(Direction.Up, new BufferedImage[] { ss.getFrame(0, 0) });
        textures.put(Direction.Down, new BufferedImage[] { ss.getFrame(0, 0) });
    }

    private void loadEnemyAttackTextures(String path, Map<Direction, BufferedImage[]> textures, int textureWidth, int textureHeight) {
        final int framesPerAnimation = 4;
        SpriteSheet ss = new SpriteSheet(path, textureWidth, textureHeight);
        textures.put(Direction.Right, new BufferedImage[] { ss.getFrame(0, 0), ss.getFrame(0, 1), ss.getFrame(0, 2), ss.getFrame(0, 3) });
        textures.put(Direction.Left, new BufferedImage[] { ss.getFrameMirrored(0, 0), ss.getFrameMirrored(0, 1), ss.getFrameMirrored(0, 2), ss.getFrameMirrored(0, 3) });
        textures.put(Direction.Up, new BufferedImage[] { ss.getFrame(0, 0) });
        textures.put(Direction.Down, new BufferedImage[] { ss.getFrame(0, 0) });
    }

    private void loadEnemyIdleTextures(String path, Map<Direction, BufferedImage[]> textures, int textureWidth, int textureHeight) {
        final int framesPerAnimation = 4;
        SpriteSheet ss = new SpriteSheet(path, textureWidth, textureHeight);
        textures.put(Direction.Right, new BufferedImage[] { ss.getFrame(0, 0), ss.getFrame(0, 1), ss.getFrame(0, 2), ss.getFrame(0, 3) });
        textures.put(Direction.Left, new BufferedImage[] { ss.getFrameMirrored(0, 0), ss.getFrameMirrored(0, 1), ss.getFrameMirrored(0, 2), ss.getFrameMirrored(0, 3) });
        textures.put(Direction.Up, new BufferedImage[] { ss.getFrame(0, 0) });
        textures.put(Direction.Down, new BufferedImage[] { ss.getFrame(0, 0) });
    }
}
