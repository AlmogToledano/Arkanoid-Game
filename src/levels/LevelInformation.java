// 314710575 Almog Toledano

package levels;

import core.Sprite;
import core.Velocity;
import gameObjects.Block;
import java.util.List;

/**
 * The LevelInformation interface represents the information and specifications
 * of a game level. It provides methods to retrieve various parameters and
 * components of the level.
 */
public interface LevelInformation {
    /**
     * Returns the number of balls in the level.
     *
     * @return the number of balls
     */
    int numberOfBalls();
    /**
     * Returns a list of the initial velocities of the balls in the level.
     * The size of the list should match the number of balls.
     *
     * @return the list of initial ball velocities
     */
    List<Velocity> initialBallVelocities();

    /**
     * Returns the speed of the paddle in the level.
     *
     * @return the paddle speed
     */
    int paddleSpeed();

    /**
     * Returns the width of the paddle in the level.
     *
     * @return the paddle width
     */
    int paddleWidth();

    /**
     * Returns the name of the level.
     * The level name is displayed at the top of the screen.
     *
     * @return the level name
     */
    String levelName();

    /**
     * Returns the background sprite of the level.
     *
     * @return the background sprite
     */
    Sprite getBackground();

    /**
     * Returns a list of the blocks that make up the level.
     * Each block contains its size, color, and location.
     *
     * @return the list of blocks
     */
    List<Block> blocks();

    /**
     * Returns the number of blocks that should be removed
     * before the level is considered to be "cleared".
     * This number should be less than or equal to the total number of blocks.
     *
     * @return the number of blocks to remove
     */
    int numberOfBlocksToRemove();
}