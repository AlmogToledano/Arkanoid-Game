// 314710575 Almog Toledano

package levels;

import core.Sprite;
import core.Velocity;
import gameObjects.Block;
import geometry.Point;
import geometry.Rectangle;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * The DirectHitLevel class implements the LevelInformation interface
 * to define the specifications of the "Direct Hit" level.
 */
public class DirectHitLevel implements LevelInformation {
    /**
     * Returns the number of balls in the level.
     *
     * @return the number of balls
     */
    @Override
    public int numberOfBalls() {
        return 1;
    }
    /**
     * Returns a list of the initial velocities of the balls in the level.
     *
     * @return the list of initial ball velocities
     */
    @Override
    public List<Velocity> initialBallVelocities() {
        List<Velocity> velocities = new ArrayList<>();
        velocities.add(new Velocity(0, -3));
        return velocities;
    }
    /**
     * Returns the speed of the paddle in the level.
     *
     * @return the paddle speed
     */
    @Override
    public int paddleSpeed() {
        return 7;
    }
    /**
     * Returns the width of the paddle in the level.
     *
     * @return the paddle width
     */
    @Override
    public int paddleWidth() {
        return 80;
    }
    /**
     * Returns the name of the level.
     *
     * @return the level name
     */
    @Override
    public String levelName() {
        return "Direct Hit";
    }
    /**
     * Returns the background sprite of the level.
     *
     * @return the background sprite
     */
    @Override
    public Sprite getBackground() {
        return new Block(new Rectangle(new Point(0, 0),
                900, 900, Color.BLACK));
    }
    /**
     * Returns a list of the blocks that make up the level.
     *
     * @return the list of blocks
     */
    @Override
    public List<Block> blocks() {
        Block block = new Block(new Rectangle(new Point(380, 220), 30, 30,
                Color.RED));
        List<Block> blocks = new ArrayList<>();
        blocks.add(block);
        return blocks;
    }
    /**
     * Returns the number of blocks to remove before the level is considered cleared.
     *
     * @return the number of blocks to remove
     */
    @Override
    public int numberOfBlocksToRemove() {
        return 1;
    }
}
