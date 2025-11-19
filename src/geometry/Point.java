// 314710575 Almog Toledano
package geometry;

/**
 * This Java class represents a Point object with x and y coordinates.
 * It contains methods to calculate the distance between two points, check if
 * two points are the same, and retrieve the x and y coordinates of the point.
 */
public class Point {
    private static final double EPSILON = 0.00001;
    private double x;
    private double y;

    /**
     * Instantiates a new Point.
     * Constructor to create a new Point with the given x and y coordinates
     *
     * @param x the x value of the point
     * @param y the y value of the point
     */
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Method to calculate the distance between two Points.
     * Calculate the difference in x and y coordinates between the points
     * Use the Pythagorean theorem to calculate the distance between
     * the two points.
     *
     * @param other the point we want to calculate the distance from
     * @return distance between the two points
     */
    public double distance(Point other) {
        double distX = this.x - other.getX();
        double distY = this.y - other.getY();
        return Math.sqrt(distX * distX + distY * distY);
    }

    /**
     * Method to check if two points are the same point.
     *
     * @param other the point we want if equal
     * @return true is the points are equal, false otherwise
     */
    public boolean equals(Point other) {
        return treshold(this.x, other.getX()) && treshold(this.y, other.getY());
    }

    /**
     * Returns the x-coordinate of this point.
     *
     * @return the x-coordinate of this point
     */
// Return the x and y values of this point
    public double getX() {
        return this.x;
    }

    /**
     * Returns the y-coordinate of this point.
     *
     * @return the y-coordinate of this point
     */
    public double getY() {
        return this.y;
    }

    /**
     * Method to check if two doubles are same or not by check if the
     * difference between two double values is smaller than a threshold value.
     *
     * @param var1 the first double value we want to compare
     * @param var2 the second double value we want to compare
     * @return True if the difference between the two values smaller than
     * epsilon, false otherwise.
     */
    public boolean treshold(double var1, double var2) {
        if (var1 > var2) {
            return Math.abs(var1 - var2) < EPSILON;
        }
        return Math.abs(var2 - var1) < EPSILON;
    }
}
