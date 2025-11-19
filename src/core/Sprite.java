// 314710575 Almog Toledano

package core;

import biuoop.DrawSurface;

/**
 * The Sprite interface represents objects that can be drawn on a DrawSurface
 * and change with time.
 */
public interface Sprite {
    /**
     *  Draw the sprite on the given DrawSurface.
     * @param d the DrawSurface on which the sprite should be drawn.
     */
    void drawOn(DrawSurface d);

    /**
     * Notify the sprite that a unit of time has passed.
     * This is used to update the state of the sprite between frames.
     */
    void timePassed();
}