// 314710575 Almog Toledano

package removers;

import game.GameLevel;
import score.Counter;
import gameObjects.Ball;
import gameObjects.Block;
import listeners.HitListener;

/**
 * The BlockRemover class is responsible for removing blocks from the game
 * when they are hit by a ball.
 */
public class BlockRemover implements HitListener {
    private GameLevel game;
    private Counter remainingBlocks;

    /**
     * Creates a new instance of BlockRemover.
     *
     * @param game          the game in which the blocks are removed
     * @param removedBlocks the counter tracking the remaining blocks
     */
    public BlockRemover(GameLevel game, Counter removedBlocks) {
            this.game = game;
            this.remainingBlocks = removedBlocks;
    }
    /**
     * Handles the hit event, removing the block from the game and updating
     * the remaining block count.
     *
     * @param beingHit  the block that was hit by the ball
     * @param hitter    the ball that hit the block
     */
    @Override
    public void hitEvent(Block beingHit, Ball hitter) {
        beingHit.removeFromGame(game);
        this.remainingBlocks.decrease(1);
        beingHit.removeHitListener(this);
    }
}
