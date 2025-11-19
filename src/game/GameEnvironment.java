// 314710575 Almog Toledano
package game;

import core.Collidable;
import core.CollisionInfo;
import geometry.Line;
import geometry.Point;

import java.util.ArrayList;
import java.util.List;


/**
 * The GameEnvironment class represents the game environment where objects can
 * collide with each other. It contains a list of collidables and methods to
 * add collidables and find the closest collision for a given trajectory.
 */
public class GameEnvironment {
    private List<Collidable> collidables;
    /**
     * Instantiates a new Game environment with an empty list of collidables.
     */
    public GameEnvironment() {
        collidables = new ArrayList<Collidable>();
    }

    /**
     * Returns the list of collidables in the game environment.
     *
     * @return the collidable list
     */
    public List<Collidable> getCollidableList() {
        return this.collidables;
    }

    /**
     * Adds a collidable object to the game environment.
     *
     * @param c the collidable object to add
     */
    public void addCollidable(Collidable c) {
        this.collidables.add(c);
    }
    /**
     * removes a collidable object from the game environment.
     *
     * @param c the collidable object to remove
     */
    public void removeCollidable(Collidable c) {
        this.collidables.remove(c);
    }

    /**
     * Finds the closest collision between the given trajectory and any of the
     * collidables in the game environment.
     * @param trajectory the trajectory to check for collision
     * @return the CollisionInfo object representing the closest collision,
     * or null if there is no collision
     */
    public CollisionInfo getClosestCollision(Line trajectory) {
        // Find all the collidables that intersect with the given trajectory
        List<Collidable> collidablesIntersect = new ArrayList<>();
        for (Collidable c : collidables) {
            if (c.getCollisionRectangle().intersectionPoints(trajectory) != null) {
                collidablesIntersect.add(c);
            }
        }
        // If there are no intersecting collidables, return null
        if (collidablesIntersect.isEmpty()) {
            return null;
        }
        // Find the closest collision among the intersecting collidables
        CollisionInfo closestCollision = null;
        double closestDistance = Double.POSITIVE_INFINITY;
        for (Collidable c : collidablesIntersect) {
            Point collisionPoint =
                    trajectory.closestIntersectionToStartOfLine(c.getCollisionRectangle());
            if (collisionPoint == null) {
                continue;
            }
            double distance = trajectory.start().distance(collisionPoint);
            // If this is the closest collision found so far,
            // update the closestCollision variable
            if (distance < closestDistance) {
                closestDistance = distance;
                closestCollision = new CollisionInfo(collisionPoint, c);
            }
        }
        return closestCollision;
    }
}