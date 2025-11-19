// 314710575 Almog Toledano
package gameObjects;

import biuoop.DrawSurface;
import biuoop.KeyboardSensor;
import core.Collidable;
import core.Sprite;
import core.Velocity;
import game.GameLevel;
import geometry.Point;
import geometry.Rectangle;


/**
 * The Paddle class implements the Sprite and Collidable interfaces and
 * represents a paddle object in the game. The paddle can move left and right,
 * and can collide with other objects in the game.
 */
public class Paddle implements Sprite, Collidable {
    private static final double EPSILON = 0.00001;
    private static final int PADDLE_HEIGHT = 10;
    private static final int FRAME_START = 30;
    private static final int FRAME_END = 770;
    private biuoop.KeyboardSensor keyboard;
    private java.awt.Color paddleColor;
    private Rectangle paddle;
    private int moveSpeed;
    private int width;

    /**
     * Constructor method for the Paddle class.
     *
     * @param keyboard the keyboard sensor for the game
     * @param color the color of the paddle
     * @param moveSpeed the speed at which the paddle moves
     * @param width the width of the paddle
     */
    public Paddle(KeyboardSensor keyboard, java.awt.Color color, int moveSpeed, int width) {
        this.keyboard = keyboard;
        this.paddleColor = color;
        this.moveSpeed = moveSpeed;
        this.width = width;
        this.paddle = new Rectangle(new Point((int) ((800 - this.width) / 2), 560),
                this.width, PADDLE_HEIGHT, color);
    }
    /**
     * Moves the paddle to the left.
     */
    public void moveLeft() {
        if (this.paddle.getUpperLeft().getX() > FRAME_START) {
            double dx = Math.max(-this.moveSpeed, FRAME_START - this.paddle.getUpperLeft().getX());
            this.paddle = new Rectangle(new Point(this.paddle.getUpperLeft().getX() + dx,
                    this.paddle.getUpperLeft().getY()), this.paddle.getWidth(),
                    this.paddle.getHeight(), this.paddleColor);
        }
    }
    /**
     * Moves the paddle to the right.
     */
    public void moveRight() {
        if (this.paddle.getUpperLeft().getX() + this.paddle.getWidth() < FRAME_END) {
            double dx = Math.min(this.moveSpeed,
                    FRAME_END - this.paddle.getWidth() - this.paddle.getUpperLeft().getX());
            this.paddle = new Rectangle(new Point(this.paddle.getUpperLeft().getX() + dx,
                    this.paddle.getUpperLeft().getY()), this.paddle.getWidth(),
                    this.paddle.getHeight(), this.paddleColor);
        }
    }
    /**
     * Implements the timePassed method of the Sprite interface.
     * Moves the paddle left or right when the left or right arrow key is
     * pressed, respectively.
     */
    @Override
    public void timePassed() {
        if (keyboard.isPressed(KeyboardSensor.LEFT_KEY)) {
            moveLeft();
        } else if (keyboard.isPressed(KeyboardSensor.RIGHT_KEY)) {
            moveRight();
        }

    }
    /**
     * Implements the drawOn method of the Sprite interface.
     * Draws the paddle on a given DrawSurface.
     * @param d the DrawSurface on which to draw the paddle
     */
    @Override
    public void drawOn(DrawSurface d) {
        paddle.fillRectangle(d);
    }

    /**
     * Implements the getCollisionRectangle method of the Collidable interface.
     * @return the Rectangle that represents the paddle's position and size
     */
    @Override
    public Rectangle getCollisionRectangle() {
        return this.paddle;
    }

    /**
     * Method to check if two doubles are same or not by check if the
     * difference between two double values is smaller than a threshold value.
     *
     * @param var1 the first double value we want to compare
     * @param var2 the second double value we want to compare
     * @return True if the difference between the two values smaller than epsilon, false otherwise.
     */
    public boolean treshold(double var1, double var2) {
        if (var1 > var2) {
            return Math.abs(var1 - var2) < EPSILON;
        }
        return Math.abs(var2 - var1) < EPSILON;
    }
    /**
     * Determines the new velocity of the object that collided with the paddle.
     * Calculates the angle and speed of the new velocity based on the region
     * of the paddle that was hit.
     * @param collisionPoint the point at which the collision occurred
     * @param currentVelocity the current velocity of the object
     * @param hitter           the ball object that caused the collision
     * @return the new velocity of the object after the collision
     */
    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        double speed = Math.sqrt(currentVelocity.getDx()
                * currentVelocity.getDx() + currentVelocity.getDy() * currentVelocity.getDy());
        // divide the paddle to regions
        double firstRegionStart = paddle.getUpperLeft().getX();
        double secondRegionStart = paddle.getUpperLeft().getX() + (this.paddle.getWidth() / 5);
        double thirdRegionStart = paddle.getUpperLeft().getX() + (this.paddle.getWidth() / 5) * 2;
        double forthRegionStart = paddle.getUpperLeft().getX() + (this.paddle.getWidth() / 5) * 3;
        double fifthRegionStart = paddle.getUpperLeft().getX() + (this.paddle.getWidth() / 5) * 4;
        double fifthRegionEnd = paddle.getUpperLeft().getX() + this.paddle.getWidth();

        // check which region in the paddle the ball with intersect and change
        // the velocity accordingly
        if (treshold(collisionPoint.getY(), paddle.getUpperLeft().getY())) {
            // first region
            if (firstRegionStart >= paddle.getUpperLeft().getX() - EPSILON
                    && collisionPoint.getX() <= secondRegionStart + EPSILON) {
                currentVelocity = Velocity.fromAngleAndSpeed(300, speed);
             // second region
            } else if (secondRegionStart >= paddle.getUpperLeft().getX() - EPSILON
                    && collisionPoint.getX() <= thirdRegionStart + EPSILON) {
                currentVelocity = Velocity.fromAngleAndSpeed(330, speed);
            // third region
            } else if (thirdRegionStart >= paddle.getUpperLeft().getX() - EPSILON
                    && collisionPoint.getX() <= forthRegionStart + EPSILON) {
                currentVelocity = Velocity.fromAngleAndSpeed(360, speed);
            // forth region
            } else if (forthRegionStart >= paddle.getUpperLeft().getX() - EPSILON
                    && collisionPoint.getX() <= fifthRegionStart + EPSILON) {
                currentVelocity = Velocity.fromAngleAndSpeed(30, speed);
            // fifth region
            } else if (fifthRegionStart >= paddle.getUpperLeft().getX() - EPSILON
                    && collisionPoint.getX() <= fifthRegionEnd + EPSILON) {
                currentVelocity = Velocity.fromAngleAndSpeed(60, speed);
            }
        }
        // check which edge in the paddle the ball with intersect and change
        // the velocity according
        // left edge
        if (treshold(collisionPoint.getX(), paddle.getUpperLeft().getX())) {
            if (collisionPoint.getY() > paddle.getUpperLeft().getY()
                    && collisionPoint.getY() < paddle.getUpperLeft().getY() + paddle.getHeight()) {
                currentVelocity = Velocity.fromAngleAndSpeed(285, speed);
            }
        // right edge
        } else if (treshold(collisionPoint.getX(), paddle.getUpperLeft().getX() + paddle.getWidth())) {
            if (collisionPoint.getY() > paddle.getUpperLeft().getY()
                    && collisionPoint.getY() < paddle.getUpperLeft().getY() + paddle.getHeight()) {
                currentVelocity = Velocity.fromAngleAndSpeed(75, speed);
            }
        }
        return currentVelocity;
    }
    /**
     * Adds the paddle to the game environment.
     * @param g object to add
     */
    public void addToGame(GameLevel g) {
        g.addSprite(this);
        g.addCollidable(this);
    }
}