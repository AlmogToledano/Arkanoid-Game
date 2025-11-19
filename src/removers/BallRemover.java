// 314710575 Almog Toledano

package removers;

import score.Counter;
import game.GameLevel;
import gameObjects.Ball;
import gameObjects.Block;
import listeners.HitListener;

/**
 * The BallRemover class is responsible for removing balls from the game when
 * they collide with blocks.
 */
public class BallRemover implements HitListener {
    private GameLevel game;
    private Counter remainingBalls;

    /**
     * Creates a new instance of BallRemover.
     *
     * @param game          the game in which the balls are removed
     * @param removedBalls  the counter tracking the remaining balls
     */
    public BallRemover(GameLevel game, Counter removedBalls) {
        this.game = game;
        this.remainingBalls = removedBalls;
    }
    /**
     * Handles the hit event, removing the ball from the game and updating
     * the remaining ball count.
     *
     * @param beingHit  the block that was hit by the ball
     * @param hitter    the ball that hit the block
     */
    @Override
    public void hitEvent(Block beingHit, Ball hitter) {
        hitter.removeFromGame(game);
        remainingBalls.decrease(1);
    }
}
