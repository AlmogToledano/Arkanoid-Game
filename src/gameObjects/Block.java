// 314710575 Almog Toledano
package gameObjects;

import biuoop.DrawSurface;
import core.Collidable;
import core.Sprite;
import core.Velocity;
import game.GameLevel;
import geometry.Line;
import geometry.Point;
import geometry.Rectangle;
import java.util.ArrayList;
import listeners.HitListener;
import listeners.HitNotifier;

import java.util.List;


/**
 * The Block class represents a rectangular block that can be hit by a ball in
 * a game of Arkanoid. The class implements both the Collidable and Sprite
 * interfaces and can be added to the game as both a collidable object and
 * a sprite.
 */
public class Block implements Collidable, Sprite, HitNotifier {
private List<HitListener> hitListeners;
    private static final double EPSILON = 0.00001;
    private Rectangle rectangle;

    /**
     * Constructor for creating a new Block object with a given rectangle shape.
     * @param rectangle the rectangle shape of the block
     */
    public Block(Rectangle rectangle) {
        this.rectangle = rectangle;
        this.hitListeners = new ArrayList<>();
    }
    /**
     * Returns the rectangle shape of the block, which represents the
     * "collision shape" of the object.
     * @return the rectangle shape of the block
     */
    @Override
    public Rectangle getCollisionRectangle() {
        return this.rectangle;
    }
    /**
     * Receives information about a collision that occurred between the block and a ball,
     * and calculates and returns the new velocity of the ball based on the force that was
     * inflicted on it by the block during the collision.
     * @param collisionPoint the point at which the collision occurred
     * @param currentVelocity the current velocity of the ball
     * @param hitter           the ball object that caused the collision
     * @return the new velocity of the ball after the collision
     */
    @Override
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        Point topLeft =  rectangle.getUpperLeft();
        Point topRight = new Point(rectangle.getUpperLeft().getX() + rectangle.getWidth(),
                rectangle.getUpperLeft().getY());
        Point bottomRight = new Point(rectangle.getUpperLeft().getX() + rectangle.getWidth(),
                rectangle.getUpperLeft().getY() + rectangle.getHeight());
        Point bottomLeft = new Point(rectangle.getUpperLeft().getX(),
                rectangle.getUpperLeft().getY() + rectangle.getHeight());

        Line top = new Line(topLeft, topRight);
        Line right = new Line(topRight, bottomRight);
        Line bottom = new Line(bottomLeft, bottomRight);
        Line left = new Line(topLeft, bottomLeft);


        // If the collision occurred on the top or bottom side of the block
        if (topLeft.getX() - EPSILON <= collisionPoint.getX() && topRight.getX() + EPSILON >= collisionPoint.getX()
                && ((treshold(topLeft.getY(), collisionPoint.getY()) && currentVelocity.getDy() > 0)
                || (treshold(bottomLeft.getY(), collisionPoint.getY())) && currentVelocity.getDy() < 0)) {
            currentVelocity = new Velocity(currentVelocity.getDx(), -currentVelocity.getDy());
        }
        // If the collision occurred on the right or left side of the block
        if (topRight.getY() - EPSILON <= collisionPoint.getY() && bottomRight.getY() + EPSILON >= collisionPoint.getY()
                && ((treshold(topRight.getX(), collisionPoint.getX()) && currentVelocity.getDx() < 0)
                || (treshold(bottomLeft.getX(), collisionPoint.getX())) && currentVelocity.getDx() > 0)) {
            currentVelocity = new Velocity(-currentVelocity.getDx(), currentVelocity.getDy());
        }
        this.notifyHit(hitter);
        return currentVelocity;
    }
    /**
     * Draws the block on a given surface.
     * @param surface the surface on which to draw the block
     */
    @Override
    public void drawOn(DrawSurface surface) {
        rectangle.fillRectangle(surface);
    }

    /**
     * Time passed.
     */
    @Override
    public void timePassed() {
        return;
    }

    /**
     * Adds the block to the game environment.
     * @param g object to add
     */
    public void addToGame(GameLevel g) {
        g.addSprite(this);
        g.addCollidable(this);
    }
    /**
     * removes the block from the game environment.
     * @param game object to add
     */
    public void removeFromGame(GameLevel game) {
        game.removeSprite(this);
        game.removeCollidable(this);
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
     * Adds a hit listener to be notified about hit events.
     *
     * @param hl the hit listener to add
     */
    public void addHitListener(HitListener hl) {
        this.hitListeners.add(hl);
    }
    /**
     * Removes a hit listener from the list of listeners to hit events.
     *
     * @param hl the hit listener to remove
     */
    public void removeHitListener(HitListener hl) {
        this.hitListeners.remove(hl);
    }
    /**
     * Notifies all registered hit listeners about a hit event.
     *
     * @param hitter the ball that caused the hit event
     */
    private void notifyHit(Ball hitter) {
        if (this.hitListeners != null) {
            // Make a copy of the hitListeners before iterating over them.
            List<HitListener> listeners = new ArrayList<HitListener>(this.hitListeners);
            // Notify all listeners about a hit event:
            for (HitListener hl : listeners) {
                hl.hitEvent(this, hitter);
            }
        }
    }
}
