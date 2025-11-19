// 314710575 Almog Toledano

package core;

import geometry.Point;
/**
 * The class represents information about a collision between two objects.
 */
public class CollisionInfo {
        private Point collisionPoint;
        private Collidable collisionObject;

    /**
     * Instantiates a new Collision info.
     * @param collisionPoint the point at which the collision occurred
     * @param collisionObject the collidable object involved in the collision
     */
    public CollisionInfo(Point collisionPoint, Collidable collisionObject) {
            this.collisionPoint = collisionPoint;
            this.collisionObject = collisionObject;
        }

    /**
     * Returns the point at which the collision occurred.
     * @return the point at which the collision occurred
     */
        public Point collisionPoint() {
            return collisionPoint;
        }

    /**
     * Returns the collidable object involved in the collision.
     * @return the collidable object involved in the collision
     */
        public Collidable collisionObject() {
            return collisionObject;
        }
}