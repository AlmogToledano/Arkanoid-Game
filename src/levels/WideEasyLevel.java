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
 * The WideEasyLevel class implements the LevelInformation interface
 * to define the specifications of the "Wide Easy" level.
 */
public class WideEasyLevel implements LevelInformation {
    /**
     * Returns the number of balls in the level.
     *
     * @return the number of balls
     */
    @Override
    public int numberOfBalls() {
        return 10;
    }
    /**
     * Returns a list of the initial velocities of the balls in the level.
     *
     * @return the list of initial ball velocities
     */
    @Override
    public List<Velocity> initialBallVelocities() {
        List<Velocity> velocities = new ArrayList<>();
        for (int i = 0; i < numberOfBalls(); i++) {
//            velocities.add(new Velocity(3, 3));
            velocities.add(Velocity.fromAngleAndSpeed((i * 10) - 45, 4));
        }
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
        return 550;
    }
    /**
     * Returns the name of the level.
     *
     * @return the level name
     */
    @Override
    public String levelName() {
        return "Wide Easy";
    }
    /**
     * Returns the background sprite of the level.
     *
     * @return the background sprite
     */
    @Override
    public Sprite getBackground() {
        return new Block(new Rectangle(new Point(0, 0),
                900, 900, Color.white));
    }
    /**
     * Returns a list of the blocks that make up the level.
     *
     * @return the list of blocks
     */
    @Override
    public List<Block> blocks() {
        List<Block> blocks = new ArrayList<>();
        Color color = Color.CYAN;
        for (int i = 0; i < 15; i++) {
            if (i >= 2 && i <= 3) {
                color = Color.PINK;
            } else if (i >= 4 && i <= 5) {
                color = Color.BLUE;
            } else if (i >= 6 && i <= 8) {
                color = Color.GREEN;
            } else if (i >= 9 && i <= 10) {
                color = Color.YELLOW;
            } else if (i >= 11 && i <= 12) {
                color = Color.ORANGE;
            } else if (i >= 13) {
                color = Color.RED;
            }
            Block block = new Block(new Rectangle(new Point(720 - i * 50, 220), 50, 20,
                    color));
            blocks.add(block);
        }
        return blocks;
    }
    /**
     * Returns the number of blocks to remove before the level is considered cleared.
     *
     * @return the number of blocks to remove
     */
    @Override
    public int numberOfBlocksToRemove() {
        return 15;
    }
}