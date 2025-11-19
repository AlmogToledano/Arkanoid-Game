// 314710575 Almog Toledano
package game;

import animations.AnimationRunner;
import animations.CountdownAnimation;
import animations.KeyPressStoppableAnimation;
import animations.PauseScreen;
import animations.Animation;
import biuoop.DrawSurface;
import biuoop.GUI;
import biuoop.KeyboardSensor;
import core.Collidable;
import core.Sprite;
import core.Velocity;
import gameObjects.Ball;
import gameObjects.Block;
import gameObjects.Paddle;
import geometry.Point;
import geometry.Rectangle;
import levels.LevelIndicator;
import levels.LevelInformation;
import removers.BallRemover;
import removers.BlockRemover;
import score.Counter;
import score.ScoreIndicator;
import score.ScoreTrackingListener;


import java.awt.Color;
import java.util.List;


/**
 * The GameLevel class represents a level in the block-breaking game.
 * It implements the Animation interface It contains a SpriteCollection of all
 * the game's Sprites, a GameEnvironment object that holds all the Collidables,
 * a GUI object for the game's graphical user interface, an AnimationRunner for
 * running the animations, and various counters for tracking remaining blocks,
 * remaining balls, and the player's score
 */
public class  GameLevel implements Animation {
    private static final int RADIUS = 5;
    private SpriteCollection sprites;
    private GameEnvironment environment;
    private GUI gui;
    private AnimationRunner runner;
    private boolean running;
    private Counter remainingBlocks;
    private Counter remainingBalls;
    private Counter score;
    private KeyboardSensor keyboard;
    private LevelInformation levelInformation;
    /**
     * Instantiates a new GameLevel.
     *
     * @param levelInformation the level information for the current level
     * @param ks the KeyboardSensor used for input
     * @param ar the AnimationRunner used for running animations
     * @param score the Counter object for tracking the player's scoree
     */
    public  GameLevel(LevelInformation levelInformation, KeyboardSensor ks, AnimationRunner ar, Counter score) {
        this.sprites = new SpriteCollection();
        this.environment = new GameEnvironment();
        this.remainingBlocks = new Counter(0);
        this.remainingBalls = new Counter(0);
        this.score = score;
        this.running = true;
        this.runner = ar;
        this.gui =  this.runner.getGui();
        this.keyboard = ks;
        this.levelInformation = levelInformation;
    }

    /**
     * Adds a Collidable object to the GameEnvironment.
     *
     * @param c the Collidable object to add
     */
    public void addCollidable(Collidable c) {
        this.environment.addCollidable(c);

    }

    /**
     * Returns the game's SpriteCollection.
     *
     * @return the SpriteCollection.
     */
    public SpriteCollection getSprites() {
        return this.sprites;
    }

    /**
     * Returns the game's GameEnvironment.
     *
     * @return the GameEnvironment
     */
    public GameEnvironment getEnvironment() {
        return this.environment;
    }

    /**
     * Adds a Sprite object to the game's SpriteCollection.
     *
     * @param s the Sprite object to add
     */
    public void addSprite(Sprite s) {
        this.sprites.addSprite(s);
    }

    /**
     * removes a Collidable object from the GameEnvironment.
     *
     * @param c the Collidable object to remove
     */
    public void removeCollidable(Collidable c) {
        this.environment.removeCollidable(c);
    }

    /**
     * removes a Sprite object from the game's SpriteCollection.
     *
     * @param s the Sprite object to remove
     */
    public void removeSprite(Sprite s) {
        this.sprites.removeSprite(s);
    }

    /**
     * Initializes the game by creating the Blocks, Ball, and Paddle objects
     * and adding them to the game.
     * Also adds the borders and death region to the game.
     * Creates and adds the score indicator.
     */
    public void initialize() {
        createBackground();
        createBlocks();
        createBalls();
        // create the Frame Blocks
        Block rightBorder = new Block(new Rectangle(new Point(770, 0), 30, 630, Color.GRAY));
        rightBorder.addToGame(this);

        Block leftBorder = new Block(new Rectangle(new Point(0, 0), 30, 630, Color.GRAY));
        leftBorder.addToGame(this);

        Block upperBorder = new Block(new Rectangle(new Point(0, 20), 800, 30, Color.GRAY));
        upperBorder.addToGame(this);

        //create the death region for the balls
        Block deathRegion = new Block(new Rectangle(new Point(0, 630), 800, 30, Color.GRAY));
        deathRegion.addToGame(this);
        BallRemover ballRemover = new BallRemover(this, remainingBalls);
        deathRegion.addHitListener(ballRemover);

        //create score indicator
        ScoreIndicator scoreIndicator = new ScoreIndicator(this.score);
        scoreIndicator.addToGame(this);
        //create level indicator
        LevelIndicator levelIndicator = new LevelIndicator(this.levelInformation);
        levelIndicator.addToGame(this);
    }

    /**
     * Creates and adds the balls to the game based on the level information.
     */
    public void createBalls() {
        List<Velocity> velocities = this.levelInformation.initialBallVelocities();
        this.remainingBalls = new Counter(this.levelInformation.numberOfBalls());
        if (levelInformation.levelName().equals("Direct Hit")) {
            Ball ball = new Ball(new Point(395, 500), RADIUS, Color.WHITE, this.environment);
            ball.setVelocity(velocities.get(0));
            ball.addToGame(this);
            return;
        }
        for (int i = 0; i < this.levelInformation.numberOfBalls(); i++) {

            Ball ball = new Ball(new Point(395, 500), RADIUS, Color.WHITE, this.environment);
            ball.setVelocity(velocities.get(i));
            ball.addToGame(this);
        }
    }

    /**
     * Creates and adds the paddle to the game.
     */
    public void createPaddle() {
        // create paddle
        Paddle paddle = new Paddle(this.keyboard, Color.YELLOW, this.levelInformation.paddleSpeed(),
                this.levelInformation.paddleWidth());
        paddle.addToGame(this);
    }

    /**
     * Creates and adds the blocks to the game. Sets up the block remover
     * and score tracking listener
     */
    public void createBlocks() {
        BlockRemover blockRemover = new BlockRemover(this, remainingBlocks);
        ScoreTrackingListener scoreTrackingListener = new ScoreTrackingListener(this.score);
        this.remainingBlocks.increase(this.levelInformation.numberOfBlocksToRemove());
        List<Block> allBlocks = this.levelInformation.blocks();
        for (Block block : allBlocks) {
            block.addHitListener(blockRemover);
            block.addHitListener(scoreTrackingListener);
            block.addToGame(this);
        }
    }

    /**
     * Creates and adds the game's background.
     */
    public void createBackground() {
        this.sprites.addSprite(this.levelInformation.getBackground());
    }
    /**
     * Returns the counter for remaining balls.
     *
     * @return the counter for remaining balls
     */
    public Counter getRemainingBalls() {
        return remainingBalls;
    }

    /**
     * Returns the counter for remaining blocks.
     *
     * @return the counter for remaining blocks
     */
    public Counter getRemainingBlocks() {
        return remainingBlocks;
    }
    /**
     * Determines whether the game should stop.
     *
     * @return true if the game should stop, false otherwise.
     */
    @Override
    public boolean shouldStop() {
        return !this.running;
    }
    /**
     * Performs one frame of the game. This method is responsible for drawing
     * the game elements on the provided draw surface,
     * updating the game logic, and checking for game-ending conditions such
     * as no remaining blocks or balls.
     *
     * @param d The draw surface on which to draw the game.
     */
    @Override
    public void doOneFrame(DrawSurface d) {
        this.sprites.drawAllOn(d);
        this.sprites.notifyAllTimePassed();
        // Check if there are no blocks remaining and end the game
        if (remainingBlocks.getValue() == 0) {
            this.score.increase(100);
            this.running = false;
        }
        // Check if there are no balls remaining and end the game
        if (remainingBalls.getValue() == 0) {
            this.running = false;
        }
        // Check if the 'p' key is pressed to pause the game
        if (this.keyboard.isPressed("p")) {
            this.runner.run(new KeyPressStoppableAnimation(this.keyboard,
                    KeyboardSensor.SPACE_KEY, new PauseScreen(this.keyboard)));
        }
    }

    /**
     * Runs the animation loop.
     */
    public void run() {
        this.createPaddle();
        this.runner.run(new CountdownAnimation(2, 3, this.sprites));
        this.running = true;
        // use our runner to run the current animation -- which is one turn of
        // the game.
        this.runner.run(this);
    }
}