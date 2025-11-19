// 314710575 Almog Toledano

package score;

import biuoop.DrawSurface;
import core.Sprite;
import game.GameLevel;

import java.awt.Color;


/**
 * The ScoreIndicator class represents a sprite that displays the current
 * score on the screen.
 */
public class ScoreIndicator implements Sprite {
    private static final int SCORE_WIDTH = 800;
    private static final int SCORE_HEIGHT = 20;
    private static final int SCORE_TEXT_SIZE = 15;
    private static final int SCORE_TEXT_X = 370;
    private static final int SCORE_TEXT_Y = 15;
    private Counter score;

    /**
     * Creates a new ScoreIndicator with the given counter.
     *
     * @param score     the score counter to display
     */
    public ScoreIndicator(Counter score) {
        this.score = score;
    }
    /**
     * Draws the score indicator on the given DrawSurface.
     *
     * @param d the DrawSurface to draw on
     */
    @Override
    public void drawOn(DrawSurface d) {
       d.setColor(Color.WHITE);
        d.fillRectangle(0, 0, SCORE_WIDTH, SCORE_HEIGHT);
        d.setColor(Color.black);
        d.drawRectangle(0, 0, SCORE_WIDTH, SCORE_HEIGHT);
        d.drawText(SCORE_TEXT_X, SCORE_TEXT_Y, "Score: " + score.getValue(), SCORE_TEXT_SIZE);
    }
    /**
     * Updates the score indicator. This method does nothing in the
     * ScoreIndicator class.
     */
    @Override
    public void timePassed() {
        return;
    }

    /**
     * Adds the score indicator to the given game.
     *
     * @param g the game to add the score indicator to
     */
    public void addToGame(GameLevel g) {
        g.addSprite(this);
    }
}
