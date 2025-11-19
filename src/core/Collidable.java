// 314710575 Almog Toledano

package core;

import gameObjects.Ball;
import geometry.Point;
import geometry.Rectangle;

/**
 * The interface Collidable.
 * Collidable objects are objects that can collide with other objects.
 */
public interface Collidable {
    /**
     * Return the "collision shape" of the object.
     *
     * @return the "collision shape" of the object.
     */
    Rectangle getCollisionRectangle();

    /**
     * Notify the object that we collided with it at collisionPoint with
     * a given velocity.
     *
     * @param hitter           the ball object that caused the collision
     * @param collisionPoint  the collision point
     * @param currentVelocity the current velocity
     * @return the new velocity
     */
    Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity);
}