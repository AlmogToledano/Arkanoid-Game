// 314710575 Almog Toledano
package animations;


import biuoop.DrawSurface;
import biuoop.KeyboardSensor;
import score.Counter;

import java.awt.Color;

/**
 * The EndGameScreen class represents the animation that is displayed at the
 * end of the game. It shows the final score and whether the player has won or lost.
 */
public class EndGameScreen implements Animation {
    private Counter finalScore;
    private boolean win;
    private boolean stop;
    private KeyboardSensor keyboardSensor;

    /**
     * Constructs a new EndGameScreen object.
     *
     * @param finalScore      the final score of the game.
     * @param win             indicates whether the player has won or lost.
     * @param ks  the keyboard sensor used to detect input.
     */
    public EndGameScreen(Counter finalScore, boolean win, KeyboardSensor ks) {
        this.win = win;
        this.finalScore = finalScore;
        this.stop = false;
        this.keyboardSensor = ks;
    }
    /**
     * Performs one frame of the end game screen animation.
     *
     * @param d the DrawSurface to draw the animation on.
     */
    @Override
    public void doOneFrame(DrawSurface d) {
        if (this.win) {
            d.setColor(Color.WHITE);
            d.fillRectangle(0, 0, 800, 600);
            d.setColor(Color.black);
            d.drawText(10, 375, "You Win! Your score is " + finalScore.getValue(), 32);
        } else {
            d.setColor(Color.WHITE);
            d.fillRectangle(0, 0, 800, 600);
            d.setColor(Color.black);
            d.drawText(10, 375, "Game Over. Your score is " + finalScore.getValue(), 32);
        }
    }
    /**
     * Checks if the end game screen animation should stop.
     *
     * @return true if the animation should stop, false otherwise.
     */
    @Override
    public boolean shouldStop() {
        return this.stop;
    }
}
