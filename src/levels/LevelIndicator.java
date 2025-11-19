// 314710575 Almog Toledano

package levels;

import biuoop.DrawSurface;
import core.Sprite;
import game.GameLevel;

/**
 * The LevelIndicator class is responsible for displaying the current level
 * information on the screen. It implements the Sprite interface to allow it to
 * be drawn on the game's draw surface.
 */
public class LevelIndicator implements Sprite {
    private static final int SCORE_TEXT_SIZE = 15;
    private static final int LEVEL_TEXT_X = 620;
    private static final int SCORE_TEXT_Y = 15;
    private LevelInformation levelInfo;

    /**
     * Creates a new LevelIndicator instance with the given level information.
     *
     * @param levelInfo the level information
     */
    public LevelIndicator(LevelInformation levelInfo) {
        this.levelInfo = levelInfo;
    }
    /**
     * Draws the level information on the given draw surface.
     *
     * @param d the draw surface to draw on
     */
    @Override
    public void drawOn(DrawSurface d) {
        d.drawText(LEVEL_TEXT_X, SCORE_TEXT_Y, "Level Name: " + this.levelInfo.levelName(), SCORE_TEXT_SIZE);
    }
    /**
     * Updates the level indicator. This method does nothing in the
     * LevelIndicator class.
     */
    @Override
    public void timePassed() {
        return;
    }
    /**
     * Adds the level indicator to the specified game level.
     *
     * @param g the game level to add the level indicator to
     */
    public void addToGame(GameLevel g) {
        g.addSprite(this);
    }
}
