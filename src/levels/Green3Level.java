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
 * The Green3Level class implements the LevelInformation interface
 * to define the specifications of the "Green 3" level.
 */
public class Green3Level implements LevelInformation {
    /**
     * Returns the number of balls in the level.
     *
     * @return the number of balls
     */
    @Override
    public int numberOfBalls() {
        return 2;
    }
    /**
     * Returns a list of the initial velocities of the balls in the level.
     *
     * @return the list of initial ball velocities
     */
    @Override
    public List<Velocity> initialBallVelocities() {
        List<Velocity> velocities = new ArrayList<>();
        velocities.add(new Velocity(3, -4));
        velocities.add(new Velocity(-3, -4));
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
        return "Green 3";
    }
    /**
     * Returns the background sprite of the level.
     *
     * @return the background sprite
     */
    @Override
    public Sprite getBackground() {
        return new Block(new Rectangle(new Point(0, 0),
                900, 900, new Color(0, 122, 12)));
    }
    /**
     * Returns a list of the blocks that make up the level.
     *
     * @return the list of blocks
     */
    @Override
    public List<Block> blocks() {
        List<Block> blocks = new ArrayList<>();
        for (int i = 0; i < 6; i++) {
            Block block = new Block(new Rectangle(new Point(720 - i * 50, 230), 50, 20,
                    Color.WHITE));
            blocks.add(block);
        }
        for (int i = 0; i < 7; i++) {
            Block block = new Block(new Rectangle(new Point(720 - i * 50, 210), 50, 20,
                    Color.BLUE));
            blocks.add(block);
        }
        for (int i = 0; i < 8; i++) {
            Block block = new Block(new Rectangle(new Point(720 - i * 50, 190), 50, 20,
                    Color.YELLOW));
            blocks.add(block);
        }
        for (int i = 0; i < 9; i++) {
            Block block = new Block(new Rectangle(new Point(720 - i * 50, 170), 50, 20,
                    Color.RED));
            blocks.add(block);
        }
        for (int i = 0; i < 10; i++) {
            Block block = new Block(new Rectangle(new Point(720 - i * 50, 150), 50, 20,
                    Color.GRAY));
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
        return 40;
    }
}