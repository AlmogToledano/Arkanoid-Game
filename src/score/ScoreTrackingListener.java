// 314710575 Almog Toledano

package score;

import gameObjects.Ball;
import gameObjects.Block;
import listeners.HitListener;

/**
 * The ScoreTrackingListener class is responsible for tracking the score
 * in the game when blocks are hit.
 */
public class ScoreTrackingListener implements HitListener {
    private Counter currentScore;

    /**
     * Creates a new ScoreTrackingListener.
     *
     * @param scoreCounter the counter to track the score
     */
    public ScoreTrackingListener(Counter scoreCounter) {
        this.currentScore = scoreCounter;
    }
    /**
     * Handles the hit event, increasing the current score by a fixed amount.
     *
     * @param beingHit the block that was hit
     * @param hitter   the ball that hit the block
     */
    @Override
    public void hitEvent(Block beingHit, Ball hitter) {
        currentScore.increase(5);
    }

    /**
     * Returns the current score.
     *
     * @return the current score
     */
    public Counter getCurrentScore() {
        return currentScore;
    }
}