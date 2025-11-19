// 314710575 Almog Toledano

package listeners;

import gameObjects.Ball;
import gameObjects.Block;

/**
 * The HitListener interface represents a listener for hit events.
 */
public interface HitListener {
    /**
     * Handles a hit event, triggered when a block is hit by a ball.
     *
     * @param beingHit the block that was hit
     * @param hitter   the ball that hit the block
     */
    void hitEvent(Block beingHit, Ball hitter);
}