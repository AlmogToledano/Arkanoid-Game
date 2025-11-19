// 314710575 Almog Toledano
package animations;

import biuoop.DrawSurface;

/**
 * The interface Animation represents a single animation in the game.
 * An animation is composed of multiple frames that are displayed
 * successively to create the illusion of motion.
 */
public interface Animation {
    /**
     * Perform one frame of the animation.
     *
     * @param d the DrawSurface to draw the animation on.
     */
    void doOneFrame(DrawSurface d);

    /**
     * Check if the animation should stop.
     *
     * @return true if the animation should stop, false otherwise.
     */
    boolean shouldStop();
}