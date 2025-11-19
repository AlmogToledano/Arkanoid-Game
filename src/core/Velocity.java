// 314710575 Almog Toledano

package core;

import geometry.Point;

/**
 * This Java class represents a 2D velocity with two components: dx and dy.
 * It has a constructor to instantiate a new velocity with specified
 * values of dx and dy. The class also provides methods to retrieve the values
 * of dx and dy, and to apply the velocity to a given point. It has a static
 * method to create a new velocity based on an angle and speed, which uses
 * trigonometric functions to calculate the values of dx and dy.
 */
public class Velocity {
    private double dx;
    private double dy;

    /**
     * Instantiates a new Velocity with the specified change in x and y.
     *
     * @param dx the change in x
     * @param dy the change in y
     */
// constructor
    public Velocity(double dx, double dy) {
        this.dx = dx;
        this.dy = dy;
    }

    /**
     * Returns the change in x.
     *
     * @return the change in x
     */
    public double getDx() {
        return dx;
    }

    /**
     * Returns the change in y.
     *
     * @return the change in y
     */
    public double getDy() {
        return dy;
    }

    /**
     * Take a point with position (x,y) and return a new point that is the
     * result of applying this velocity to the specified point.
     *
     * @param p the point to apply the velocity to
     * @return the new point after the velocity is applied
     */
    public Point applyToPoint(Point p) {
        double newX = p.getX() + dx;
        double newY = p.getY() + dy;
        return new Point(newX, newY);
    }

    /**
     * his method takes an angle in degrees and a speed, and returns a new
     * velocity object with a horizontal and vertical component.
     * The method calculates the horizontal and vertical components of the
     * velocity based on the angle and speed parameters using trigonometric
     * functions, and returns the resulting velocity object.
     *
     * @param angle the angle in degrees
     * @param speed the speed of the velocity
     * @return the new velocity
     */
    public static Velocity fromAngleAndSpeed(double angle, double speed) {
        // convert angle to radians
        // calculate the horizontal velocity
        double dx = speed * Math.sin(Math.toRadians(angle));
        // calculate the vertical velocity with negative sign because the y
        // pivot is inverted.
        double dy = -speed * Math.cos(Math.toRadians(angle));
        return new Velocity(dx, dy);
    }
}