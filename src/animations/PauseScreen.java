// 314710575 Almog Toledano

package animations;

import biuoop.DrawSurface;
import biuoop.KeyboardSensor;

/**
 * The PauseScreen class represents the animation that is displayed when
 * the game is paused. It shows a message instructing the player to press a
 * key to continue.
 */
public class PauseScreen implements Animation {
    private KeyboardSensor keyboard;
    private boolean stop;
    /**
     * Constructs a new PauseScreen object.
     *
     * @param k the keyboard sensor used to detect key presses.
     */
    public PauseScreen(KeyboardSensor k) {
        this.keyboard = k;
        this.stop = false;
    }
    /**
     * Performs one frame of the pause screen animation.
     *
     * @param d the DrawSurface to draw the animation on.
     */
    @Override
    public void doOneFrame(DrawSurface d) {
        d.drawText(10, d.getHeight() / 2, "paused -- press space to continue", 32);
    }
    /**
     * Checks if the pause screen animation should stop.
     *
     * @return true if the animation should stop, false otherwise.
     */
    @Override
    public boolean shouldStop() {
        return this.stop;
    }
}