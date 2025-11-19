// 314710575 Almog Toledano
package animations;

import biuoop.DrawSurface;
import biuoop.GUI;
import biuoop.Sleeper;

/**
 * The AnimationRunner class is responsible for running animations in a game.
 * It handles the timing and display of animation frames.
 */
public class AnimationRunner {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private GUI gui;
    private int framesPerSecond;
    private Sleeper sleeper;

    /**
     * Constructs a new AnimationRunner object.
     * Initializes the GUI, frames per second, and Sleeper.
     */
    public AnimationRunner() {
        this.framesPerSecond = 60;
        this.gui = new GUI("Arkanoid", WIDTH, HEIGHT);
        this.sleeper = new Sleeper();
    }
    /**
     * Runs the given animation.
     * The method displays the animation frames successively until the
     * animation should stop.
     *
     * @param animation the animation to run.
     */
    public void run(Animation animation) {
        int millisecondsPerFrame = 1000 / this.framesPerSecond;
        while (!animation.shouldStop()) {
            long startTime = System.currentTimeMillis(); // timing
            DrawSurface d = gui.getDrawSurface();

            animation.doOneFrame(d);

            gui.show(d);
            long usedTime = System.currentTimeMillis() - startTime;
            long milliSecondLeftToSleep = millisecondsPerFrame - usedTime;
            if (milliSecondLeftToSleep > 0) {
                this.sleeper.sleepFor(milliSecondLeftToSleep);
            }
        }
    }
    /**
     * Returns the GUI object used by the AnimationRunner.
     *
     * @return the GUI object.
     */
    public GUI getGui() {
        return this.gui;
    }
}