// 314710575 Almog Toledano
package gameObjects;

import biuoop.DrawSurface;
import core.CollisionInfo;
import core.Sprite;
import core.Velocity;
import game.GameLevel;
import game.GameEnvironment;
import geometry.Line;
import geometry.Point;

import java.awt.Color;


/**
 * This class represents a Ball object with its properties and behavior.
 * It has two constructors to create a ball object, the first
 * one takes a Point and the second one takes x and y
 * coordinates, The class provides public methods to access and modify
 * the ball's properties.The setVelocity() method create a new velocity to the
 * ball, The moveOneStep() method calculates the next position of the ball
 * based on its velocity, checks for collisions with objects,
 * and updates the ball's velocity accordingly.
 */
public class Ball implements Sprite {
    private Point ballCenter;
    private int ballRadius;
    private Color ballColor;
    private Velocity ballVelocity;
    private GameEnvironment environment;

    /**
     * Instantiates a new Ball with the specified center, radius, color,
     * velocity, and frame boundaries.
     *
     * @param center      the center point of the ball
     * @param r           the radius of the ball
     * @param color       the color of the ball
     * @param environment the envir
     */
    public Ball(Point center, int r, Color color, GameEnvironment environment) {
        this.ballCenter = center;
        this.ballRadius = r;
        this.ballColor = color;
        this.ballVelocity = new Velocity(0, 0);
        this.environment = environment;
    }
    /**
     * Gets the x-coordinate of the center of the ball.
     *
     * @return the x-coordinate of the center of the ball
     */
    public int getX() {
        return (int) ballCenter.getX();
    }

    /**
     * Gets the y-coordinate of the center of the ball.
     *
     * @return the y-coordinate of the center of the ball
     */
    public int getY() {
        return (int) ballCenter.getY();
    }

    /**
     * Gets the size (radius) of the ball.
     *
     * @return the size (radius) of the ball
     */
    public int getSize() {
        return ballRadius;
    }

    /**
     * Gets the color of the ball.
     *
     * @return the color of the ball
     */
    public Color getColor() {
        return ballColor;
    }
    /**
     * Draw the ball on the given DrawSurface.
     *
     * @param surface the DrawSurface on which to draw the ball.
     */
    @Override
    public void drawOn(DrawSurface surface) {
        surface.setColor(ballColor);
        surface.fillCircle((int) ballCenter.getX(),
                (int) ballCenter.getY(), ballRadius);
        surface.setColor(Color.BLACK);
        surface.drawCircle((int) ballCenter.getX(),
                (int) ballCenter.getY(), ballRadius);
    }

    /**
     * Set the velocity of the ball to the specified Velocity.
     *
     * @param v the new Velocity of the ball.
     */
    public void setVelocity(Velocity v) {
        this.ballVelocity = v;
    }

    /**
     * Set the velocity of the ball to the specified dx and dy values.
     *
     * @param dx the change in x coordinate.
     * @param dy the change in y coordinate.
     */
    public void setVelocity(double dx, double dy) {
        this.ballVelocity = new Velocity(dx, dy);
    }

    /**
     * Return's the current Velocity of the ball.
     * @return the current Velocity of the ball.
     */
    public Velocity getVelocity() {
        return ballVelocity;

    }
    /**
     * This method is responsible for moving the ball one step based on its
     * current velocity, and handling the collision with collidable object.
     * It calculates the next center of the ball based on its
     * current velocity, checks if the ball hits collidable object,
     * and if it does, it reverses its velocity accordingly. Finally, it
     * moves the ball center according to its current velocity.
     */
    public void moveOneStep() {
        // Calculate the next center of the ball based on its current velocity
        double nextX = this.ballCenter.getX() + this.ballVelocity.getDx();
        double nextY = this.ballCenter.getY() + this.ballVelocity.getDy();
        // Calculate the ball trajectory
        Line trajectory = new Line(this.ballCenter, new Point(nextX, nextY));

        // Check if moving on the trajectory will hit anything
        CollisionInfo closestCollision = this.environment.getClosestCollision(trajectory);

        if (closestCollision == null) {
            // No collision detected - move the ball to the end of the trajectory
            this.ballCenter = new Point(nextX, nextY);
        } else {
            // A collision was detected - move the ball to just before the collision point
            Point collisionPoint = closestCollision.collisionPoint();
            // Notify the hit object that a collision occurred and update the velocity
            this.ballVelocity = closestCollision.collisionObject().hit(this, collisionPoint, this.ballVelocity);
        }
    }
    /**
     * Moves the ball one step according to its velocity.
     */
    @Override
    public void timePassed() {
        moveOneStep();
    }

    /**
     * Returns the center point of the ball.
     * @return the center point of the ball.r
     */
    public Point getCenter() {
        return this.ballCenter;
    }
    /**
     * Sets the center point of the ball.
     * @param p the new center point of the ball.
     */
    public void setCenter(Point p) {
        ballCenter = p;
    }
    /**
     * Adds this ball to the given game as a sprite.
     * @param g the game to add the ball to.
     */
    public void addToGame(GameLevel g) {
        g.addSprite(this);
    }
    /**
     * Sets the game environment for the ball.
     * @param environment the game environment for the ball.
     */
    public void setEnvironment(GameEnvironment environment) {
        this.environment = environment;
    }
    /**
     * Sets the game environment for the ball.
     * @param game the game environment for the ball.
     */
    public void removeFromGame(GameLevel game) {
        game.removeSprite(this);
    }
}


