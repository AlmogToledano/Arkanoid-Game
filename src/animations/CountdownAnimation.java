// 314710575 Almog Toledano
package animations;

import biuoop.DrawSurface;
import game.SpriteCollection;

import java.awt.Color;

/**
 * The CountdownAnimation class represents an animation that displays a
 * countdown on the screen. It starts from a specified count and counts down
 * to 0 over a given duration.
 */
public class CountdownAnimation implements Animation {
    private int countFrom;
    private double numOfSeconds;
    private SpriteCollection gameScreen;
    private boolean running;
    private long initiationTime;
    private int startCount;

    /**
     * Constructs a new CountdownAnimation object.
     *
     * @param numOfSeconds the duration of the countdown animation in seconds.
     * @param countFrom    the number to count down from.
     * @param gameScreen   the SpriteCollection representing the game screen.
     */
    public CountdownAnimation(double numOfSeconds, int countFrom, SpriteCollection gameScreen) {
        this.countFrom = countFrom;
        this.gameScreen = gameScreen;
        this.numOfSeconds = numOfSeconds * 1000;
        this.startCount = countFrom;
        this.running = true;
        this.initiationTime = System.currentTimeMillis();
    }
    /**
     * Performs one frame of the countdown animation.
     *
     * @param d the DrawSurface to draw the animation on.
     */
    @Override
    public void doOneFrame(DrawSurface d) {
        this.gameScreen.drawAllOn(d);
        d.setColor(Color.YELLOW);
        d.drawText(375, 400, Integer.toString(this.countFrom), 150);
        if (System.currentTimeMillis() - this.initiationTime
                > this.numOfSeconds / this.startCount) {
            this.initiationTime = System.currentTimeMillis();
            this.countFrom--;
        }
        if (this.countFrom == 0) {
            this.running = false;
        }
    }
    /**
     * Checks if the countdown animation should stop.
     *
     * @return true if the countdown animation should stop, false otherwise.
     */
    @Override
    public boolean shouldStop() {
        return !this.running;
    }
}