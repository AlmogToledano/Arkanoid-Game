// 314710575 Almog Toledano
package geometry;

import java.util.ArrayList;
import java.util.List;

/**
 * This Java class represents a Line object start and end points.
 * It contains methods to calculate the length of a line, calculate the middle
 * point of the line check if two Lines are the same even if the start and end
 * points written in reverse order,  retrieve the start and end points of a line
 * there are 2 methods that check for intersection, one return true or false,
 * and one return the intersection point.
 */
public class Line {
    private static final double EPSILON = 0.00001;
    private Point start;
    private Point end;

    /**
     * Instantiates a new Line.
     * Constructor to create a new Line with the given start and end points
     *
     * @param start the start point of the line
     * @param end   the end point of the line
     */
// constructors
    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    /**
     * Instantiates a new Line.
     * Constructor to create a new Line with given x and y coordinates for each
     * point, start and end of the line.
     *
     * @param x1 the x of the start point of the line
     * @param y1 the y of the start point of the line
     * @param x2 the x of the end point of the line
     * @param y2 the y of the end point of the line
     */
    public Line(double x1, double y1, double x2, double y2) {
        this.start = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }

    /**
     * Length double.
     * Method that calculate the length of a line by calculate the distance
     * between two points using distance method
     *
     * @return Return the length of the line.
     */
    public double length() {
        double lineLength = start.distance(end);
        return lineLength;
    }

    /**
     * Method that calculates the middle point of the line segment by finding
     * the average of the x and y coordinates of the start and end points.
     *
     * @return Returns the middle point of the line
     */
    public Point middle() {
        double midX = (start.getX() + end.getX()) / 2;
        double midY = (start.getY() + end.getY()) / 2;
        return new Point(midX, midY);
    }

    /**
     * Returns the start point of the line.
     *
     * @return the start point of the line
     */
    public Point start() {
        return this.start;
    }

    /**
     * Returns the end point of the line.
     *
     * @return the end point of the line
     */
    public Point end() {
        return this.end;
    }

    /**
     * Method that checks if this Line is intersecting with another Line.
     * By using the equasion of a line : y=mx+n , its check if the two line
     * shared a point (by compare the equasion of a line of both lines and
     * isolate x and y) , and if the shared point is between the end and the
     * start point of the line. The method divide to multiply checks to cover
     * all the cases, and to not make an illegal mathematical operations like
     * division by 0.
     *
     * @param other the line that we check intersection with
     * @return True if the two lines are intersecting, false otherwise
     */
    public boolean isIntersecting(Line other) {
        double minThisX = Math.min(this.start.getX(), this.end.getX());
        double minThisY = Math.min(this.start.getY(), this.end.getY());
        double maxThisX = Math.max(this.start.getX(), this.end.getX());
        double maxThisY = Math.max(this.start.getY(), this.end.getY());
        double minOtherX = Math.min(other.start.getX(), other.end.getX());
        double minOtherY = Math.min(other.start.getY(), other.end.getY());
        double maxOtherX = Math.max(other.start.getX(), other.end.getX());
        double maxOtherY = Math.max(other.start.getY(), other.end.getY());

        if (equals(other)) {
            return true;
        }
        // check if lines intersect at their edges
        if ((treshold(this.start.getX(), other.end.getX()))
                && (treshold(this.start.getY(), other.end.getY()))) {
            return true;
        }
        if ((treshold(other.start.getX(), this.end.getX()))
                && (treshold(other.start.getY(), this.end.getY()))) {
            return true;
        }
        if ((treshold(this.start.getX(), other.start.getX()))
                && (treshold(this.start.getY(), other.start.getY()))) {
            return true;
        }
        if ((treshold(other.end.getX(), this.end.getX()))
                && (treshold(other.end.getY(), this.end.getY()))) {
            return true;
        }
        // if both parallel to Y pivot
        if (treshold(this.start.getX(), this.end.getX())
                && treshold(other.start.getX(), other.end.getX())) {
            // check if they have the same X values
            if (treshold(this.start.getX(), other.start.getX())) {
                // if both and on the same X, check if they shared Y values,
                // by check if one line start or end point is on the other line
                // with consider epsilon
                if (other.start.getY() >= minThisY - EPSILON
                        && other.start.getY() <= maxThisY + EPSILON
                        || other.end.getY() >= minThisY - EPSILON
                        && other.end.getY() <= maxThisY + EPSILON
                        || this.start.getY() >= minOtherY - EPSILON
                        && this.start.getY() <= maxOtherY + EPSILON
                        || this.end.getY() >= minOtherY - EPSILON
                        && this.end.getY() <= maxOtherY + EPSILON) {
                    // shared Y values
                    return true;
                }
                // not share Y values
                return false;
            }
            // both parallels to Y pivot but not at the same X
            return false;
        }
        // checks for not divide by 0
        // if 'this' parallel to Y pivot and 'other' is not
        if (treshold(this.start.getX(), this.end.getX())) {
            // check incline by m = (y1-y2)/(x1-x2)
            double incline2 = (other.start.getY() - other.end.getY())
                    / (other.start.getX() - other.end.getX());
            // check for the n in the y=mx+n, by isolate him, n=y-mx
            double variable2 = other.start.getY()
                    - (incline2 * other.start.getX());
            // can use any X of the first line because all x are the same
            double intersectY = incline2 * this.start.getX() + variable2;
            // check if the x and y values are on both lines, by check
            // if the y that we get on both lines and if the x of one line
            // is on the other with consider epsilon
            if (intersectY >= minThisY - EPSILON
                    && intersectY <= maxThisY + EPSILON
                    && intersectY >= minOtherY - EPSILON
                    && intersectY <= maxOtherY + EPSILON
                    && this.start.getX() >= minOtherX - EPSILON
                    && this.start.getX() <= maxOtherX + EPSILON) {
                return true;
            }
            return false;
        }
        // if 'other' parallel to Y pivot and 'this' is not
        if (treshold(other.start.getX(), other.end.getX())) {
            // check incline by m = (y1-y2)/(x1-x2)
            double incline1 = (this.start.getY() - this.end.getY())
                    / (this.start.getX() - this.end.getX());
            // check for the n in the y=mx+n, by isolate him, n=y-mx
            double variable1 = this.start.getY()
                    - (incline1 * this.start.getX());
            // can use any X of the first line because all x are the same
            double intersectY = incline1 * other.start.getX() + variable1;
            // check if the x and y values are on both lines, by check
            // if the y that we get on both lines and if the x of one line
            // is on the other with consider epsilon
            if (intersectY >= minThisY - EPSILON
                    && intersectY <= maxThisY + EPSILON
                    && intersectY >= minOtherY - EPSILON
                    && intersectY <= maxOtherY + EPSILON
                    && other.start.getX() >= minThisX - EPSILON
                    && other.start.getX() <= maxThisX + EPSILON) {
                // on both lines
                return true;
            }
            // otherwise
            return false;
        }
        // if both not parallel to Y pivot
        // check incline by m = (y1-y2)/(x1-x2) for both lines
        double incline1 = (this.start.getY() - this.end.getY())
                / (this.start.getX() - this.end.getX());
        double incline2 = (other.start.getY() - other.end.getY())
                / (other.start.getX() - other.end.getX());
        // check for the n in the y=mx+n, by isolate him, n=y-mx, for
        // both lines
        double variable1 = this.start.getY()
                - (incline1 * this.start.getX());
        double variable2 = other.start.getY()
                - (incline2 * other.start.getX());
        // to not divide by 0
        // different incline
        if (!treshold(incline1, incline2)) {
            // find the x interserction by compare the equasion of a line of
            // both lines and isolate x (m1x+a = m2x+b so x=(b-a)/(m1-m2)
            double intersectX = (variable2 - variable1)
                    / (incline1 - incline2);
            // check if the x is on both lines, if so than the y is on
            // the both lines too, by check if the x that we get on both
            // lines between the limits (start and end point)
            // with consider epsilon
            if (intersectX >= minThisX - EPSILON
                    && intersectX <= maxThisX + EPSILON
                    && intersectX >= minOtherX - EPSILON
                    && intersectX <= maxOtherX + EPSILON) {
                // on both lines
                return true;
            }
            return false;
        }
        // if the incline are same
        if (treshold(variable1, variable2)) {
            // if they have the same equasion of a line, check if shared
            // X values by check if the x that we get on both
            // lines between the limits (start and end point)
            // with consider epsilon
            if (other.start.getX() >= minThisX - EPSILON
                    && other.start.getX() <= maxThisX + EPSILON
                    || other.end.getX() >= minThisX - EPSILON
                    && other.end.getX() <= maxThisX + EPSILON
                    || this.start.getX() >= minOtherX - EPSILON
                    && this.start.getX() <= maxOtherX + EPSILON
                    || this.end.getX() >= minOtherX - EPSILON
                    && this.end.getX() <= maxOtherX + EPSILON) {
                // shared X values
                return true;
            }
            return false;
        }
        return false;
    }

    /**
     * Method that checks if this Line is intersecting with another Line.
     * By using the equasion of a line : y=mx+n , its check if the two line
     * shared a point (by compare the equasion of a line of both lines and
     * isolate x and y) , and if the shared point is between the end and the
     * start point of the line. The method divide to multiply checks to cover
     * all the cases, and to not make an illegal mathematical operations like
     * division by 0.
     *
     * @param other the line that we check intersection with
     * @return the intersection point if intersect exactly one time between the
     * given limits(start and end points of the line) and null if intersect
     * infinite times or zero times.
     */
    public Point intersectionWith(Line other) {
        double minThisX = Math.min(this.start.getX(), this.end.getX());
        double minThisY = Math.min(this.start.getY(), this.end.getY());
        double maxThisX = Math.max(this.start.getX(), this.end.getX());
        double maxThisY = Math.max(this.start.getY(), this.end.getY());
        double minOtherX = Math.min(other.start.getX(), other.end.getX());
        double minOtherY = Math.min(other.start.getY(), other.end.getY());
        double maxOtherX = Math.max(other.start.getX(), other.end.getX());
        double maxOtherY = Math.max(other.start.getY(), other.end.getY());

        if (isIntersecting(other)) {
            if (equals(other)) {
                return null;
            }
            // checks for not divide by 0
            // if both parallel to Y pivot
            if (treshold(this.start.getX(), this.end.getX())
                    && treshold(other.start.getX(), other.end.getX())) {
                // check if they have the same X values
                if (treshold(this.start.getX(), other.start.getX())) {
                    // there are 4 cases to one intersection point
                    // if this start and other end same point
                    if ((treshold(this.start.getX(), other.end.getX()))
                            && (treshold(this.start.getY(), other.end.getY()))) {
                        // if there is inclusion
                        if (other.start.getY() >= minThisY - EPSILON
                                && other.start.getY() <= maxThisY + EPSILON
                                || this.end.getY() >= minOtherY - EPSILON
                                && this.end.getY() <= maxOtherY + EPSILON) {
                            return null;
                        }
                        return this.start;
                    }
                    // if other start and this end same point
                    if ((treshold(other.start.getX(), this.end.getX()))
                            && (treshold(other.start.getY(), this.end.getY()))) {
                        // if there is inclusion
                        if (other.end.getY() >= minThisY - EPSILON
                                && other.end.getY() <= maxThisY + EPSILON
                                || this.start.getY() >= minOtherY - EPSILON
                                && this.start.getY() <= maxOtherY + EPSILON) {
                            return null;
                        }
                        return other.start;
                    }
                    // if this start and other start same point
                    if ((treshold(this.start.getX(), other.start.getX()))
                            && (treshold(this.start.getY(),
                            other.start.getY()))) {
                        // if there is inclusion
                        if (other.end.getY() >= minThisY - EPSILON
                                && other.end.getY() <= maxThisY + EPSILON
                                || this.end.getY() >= minOtherY - EPSILON
                                && this.end.getY() <= maxOtherY + EPSILON) {
                            return null;
                        }
                        return this.start;
                    }
                    // if this end and other end same point
                    if ((treshold(other.end.getX(), this.end.getX()))
                            && (treshold(other.end.getY(), this.end.getY()))) {
                        // if there is inclusion
                        if (other.start.getY() >= minThisY - EPSILON
                                && other.start.getY() <= maxThisY + EPSILON
                                || this.start.getY() >= minOtherY - EPSILON
                                && this.start.getY() <= maxOtherY + EPSILON) {
                            return null;
                        }
                        return other.end;
                    }
                }
                // if they don't have the same X
                return null;
            }
            // if 'this' parallel to Y pivot and 'other' is not
            if (treshold(this.start.getX(), this.end.getX())) {
                // check incline by m = (y1-y2)/(x1-x2)
                double incline2 = (other.start.getY() - other.end.getY())
                        / (other.start.getX() - other.end.getX());
                // check for the n in the y=mx+n, by isolate him, n=y-mx
                double variable2 = other.start.getY()
                        - (incline2 * other.start.getX());
                // can use any X of the first line because all x are the same
                double intersectY = incline2 * this.start.getX() + variable2;
                // check if the y is on both lines, if so than the x is on
                // the both lines too, by check if the y that we get on both
                // lines between the limits (start and end point)
                if (intersectY >= minThisY - EPSILON
                        && intersectY <= maxThisY + EPSILON
                        && intersectY >= minOtherY - EPSILON
                        && intersectY <= maxOtherY + EPSILON
                        && this.start.getX() >= minOtherX - EPSILON
                        && this.start.getX() <= maxOtherX + EPSILON) {
                    return new Point(this.start.getX(), intersectY);
                }
                return null;
            }
            // if 'other' parallel to Y pivot and 'this' is not
            if (treshold(other.start.getX(), other.end.getX())) {
                // check incline by m = (y1-y2)/(x1-x2)
                double incline1 = (this.start.getY() - this.end.getY())
                        / (this.start.getX() - this.end.getX());
                // check for the n in the y=mx+n, by isolate him, n=y-mx
                double variable1 = this.start.getY()
                        - (incline1 * this.start.getX());
                // can use any X of the first line because all x are the same
                double intersectY = incline1 * other.start.getX() + variable1;
                // check if the y is on both lines, if so than the x is on
                // the both lines too, by check if the y that we get on both
                // lines between the limits (start and end point)
                if (intersectY >= minThisY - EPSILON
                        && intersectY <= maxThisY + EPSILON
                        && intersectY >= minOtherY - EPSILON
                        && intersectY <= maxOtherY + EPSILON
                        && other.start.getX() >= minThisX - EPSILON
                        && other.start.getX() <= maxThisX + EPSILON) {
                    return new Point(other.start.getX(), intersectY);
                }
                return null;
            }
            // if both are not parallel to Y pivot
            // check incline by m = (y1-y2)/(x1-x2) for both lines
            double incline1 = (this.start.getY() - this.end.getY())
                    / (this.start.getX() - this.end.getX());
            double incline2 = (other.start.getY() - other.end.getY())
                    / (other.start.getX() - other.end.getX());
            // check for the n in the y=mx+n, by isolate him, n=y-mx, for
            // both lines
            double variable1 = this.start.getY()
                    - (incline1 * this.start.getX());
            double variable2 = other.start.getY()
                    - (incline2 * other.start.getX());
            // check for not divide by 0
            // different incline
            if (!treshold(incline1, incline2)) {

                // if this start and other end same point
                if ((treshold(this.start.getX(), other.end.getX()))
                        && (treshold(this.start.getY(), other.end.getY()))) {
                    return this.start;
                }
                // if this end and other start same point
                if ((treshold(other.start.getX(), this.end.getX()))
                        && (treshold(other.start.getY(), this.end.getY()))) {
                    return other.start;
                }
                // if this start and other start same point
                if ((treshold(this.start.getX(), other.start.getX()))
                        && (treshold(this.start.getY(), other.start.getY()))) {
                    return this.start;
                }
                // if this end and other end same point
                if ((treshold(other.end.getX(), this.end.getX()))
                        && (treshold(other.end.getY(), this.end.getY()))) {
                    return other.end;
                }
                // find the x interserction by compare the equasion of a line of
                // both lines and isolate x (m1x+a = m2x+b so x=(b-a)/(m1-m2)
                // and use this x to find y
                double intersectX = (variable2 - variable1)
                        / (incline1 - incline2);
                double intersectY = incline1 * intersectX + variable1;
                // check if the x is on both lines, if so than the y is on
                // the both lines too, by check if the x that we get on both
                // lines between the limits (start and end point)
                if (intersectX >= minThisX - EPSILON
                        && intersectX <= maxThisX + EPSILON
                        && intersectX >= minOtherX - EPSILON
                        && intersectX <= maxOtherX + EPSILON) {
                    return new Point(intersectX, intersectY);
                }
                return null;
            }
            //same incline
            // same equasion of a line
            if (treshold(variable1, variable2)) {
                // there are 4 cases to one intersection point
                // if this start and other end same point
                if ((treshold(this.start.getX(), other.end.getX()))
                        && (treshold(this.start.getY(), other.end.getY()))) {
                    // if there is inclusion
                    if (other.start.getX() >= minThisX - EPSILON
                            && other.start.getX() <= maxThisX + EPSILON
                            || this.end.getX() >= minOtherX - EPSILON
                            && this.end.getX() <= maxOtherX + EPSILON) {
                        return null;
                    }
                    return this.start;
                }
                // if this end and other start same point
                if ((treshold(other.start.getX(), this.end.getX()))
                        && (treshold(other.start.getY(), this.end.getY()))) {
                    // if there is inclusion
                    if (other.end.getX() >= minThisX - EPSILON
                            && other.end.getX() <= maxThisX + EPSILON
                            || this.start.getX() >= minOtherX - EPSILON
                            && this.start.getX() <= maxOtherX + EPSILON) {
                        return null;
                    }
                    return other.start;
                }
                // if this start and other start same point
                if ((treshold(this.start.getX(), other.start.getX()))
                        && (treshold(this.start.getY(), other.start.getY()))) {
                    // if there is inclusion
                    if (other.end.getX() >= minThisX - EPSILON
                            && other.end.getX() <= maxThisX + EPSILON
                            || this.end.getX() >= minOtherX - EPSILON
                            && this.end.getX() <= maxOtherX + EPSILON) {
                        return null;
                    }
                    return this.start;
                }
                // if this end and other end same point
                if ((treshold(other.end.getX(), this.end.getX()))
                        && (treshold(other.end.getY(), this.end.getY()))) {
                    // if there is inclusion
                    if (other.start.getX() >= minThisX - EPSILON
                            && other.start.getX() <= maxThisX + EPSILON
                            || this.start.getX() >= minOtherX - EPSILON
                            && this.start.getX() <= maxOtherX + EPSILON) {
                        return null;
                    }
                    return other.end;
                }
                // not share or share infinite points
                return null;
            }
            return null;
        }
        // lines not intersect at all
        return null;
    }

    /**
     * Equals boolean.
     * Method that checks whether two lines are equal by comparing the X and
     * Y coordinates of their start and end points, The order is not important.
     *
     * @param other the line we compared with
     * @return True if the same line, false otherwise
     */
    public boolean equals(Line other) {
        // this start = other start and this end = other end
        if (treshold(this.start.getX(), other.start.getX())
                && treshold(this.start.getY(), other.start.getY())
                && treshold(this.end.getX(), other.end.getX())
                && treshold(this.end.getY(), other.end.getY())) {
            return true;
        }
        // this start = other end and this end = other start
        if (treshold(this.start.getX(), other.end.getX())
                && treshold(this.start.getY(), other.end.getY())
                && treshold(this.end.getX(), other.start.getX())
                && treshold(this.end.getY(), other.start.getY())) {
            return true;
        }
        return false;
    }
    /**
     * Finds the closest intersection point to the start of the line of the
     * current object with a given rectangle. Returns null if there are no
     * intersection points.
     * @param rect the rectangle to check for intersection points with the
     *             current object's line.
     * @return the closest intersection point to the start of the line of the
     * current object with the given rectangle.
     */
    public Point closestIntersectionToStartOfLine(Rectangle rect) {
        // Get all intersection points of the current object's line with the
        // given rectangle
        List<Point> allPoints = rect.intersectionPoints(this);
        if (allPoints.isEmpty()) {
            return null;
        }
        // Create a new list containing only non-null intersection points
        List<Point> onlyRealPoints = new ArrayList<>();
        for (int i = 0; i < allPoints.size(); i++) {
            if (allPoints.get(i) == null) {
                continue;
            }
            onlyRealPoints.add(allPoints.get(i));
        }
        if (onlyRealPoints.isEmpty()) {
            return null;
        }
        // Find the closest intersection point to the start of the line of
        // the current object
        Point savePoint = onlyRealPoints.get(0);
        double saveDistance = this.start().distance(savePoint);
        for (int i = 1; i < onlyRealPoints.size(); i++) {
            Point currentPoint = onlyRealPoints.get(i);
            if (currentPoint == null) {
                continue;
            }
            double currentDistance = this.start().distance(currentPoint);
            if (currentDistance < saveDistance) {
                saveDistance = currentDistance;
                savePoint = currentPoint;
            }
        }
        return savePoint;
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