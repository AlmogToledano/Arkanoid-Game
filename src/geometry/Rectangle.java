// 314710575 Almog Toledano
package geometry;

import biuoop.DrawSurface;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * The Rectangle class, creates a rectangle shape, with an upper-left point,
 * width, height, and color. Its also have method to check for intersection
 * points between the rectangle and a given line.
 */
public class Rectangle {
    private static final double EPSILON = 0.00001;
    private Point upperLeft;
    private double width;
    private double height;
    private Color rectColor;
    /**
     * Creates a new rectangle with the specified upper-left point,
     * width, height, and color.
     * @param upperLeft the upper-left point of the rectangle.
     * @param width the width of the rectangle.
     * @param height the height of the rectangle.
     * @param color the color of the rectangle.
     */
    public Rectangle(Point upperLeft, double width, double height, Color color) {
        this.upperLeft = upperLeft;
        this.width = width;
        this.height = height;
        this.rectColor = color;
    }
    /**
     * Creates a new rectangle with the specified upper-left point,
     * width, height, and color.
     * @param upperLeft the upper-left point of the rectangle.
     * @param width the width of the rectangle.
     * @param height the height of the rectangle.
     */
    public Rectangle(Point upperLeft, double width, double height) {
        this.upperLeft = upperLeft;
        this.width = width;
        this.height = height;
        this.rectColor = Color.BLACK;
    }
    /**
     * Sets new color rectangle .
     * @param rectColor the color of the rectangle.
     */
    public void setRectColor(Color rectColor) {
        this.rectColor = rectColor;
    }

    /**
     * IReturns a list of intersection points between the rectangle and a given line.
     * @param line the line to check for intersection.
     * @return a (possibly empty) list of intersection points between
     * the rectangle and the line.
     */
// Return a (possibly empty) List of intersection points
    // with the specified line.
    public List<Point> intersectionPoints(Line line) {
        // Create four lines representing the sides of the rectangle
        Point topLeft = upperLeft;
        Point topRight = new Point(upperLeft.getX() + this.getWidth(), upperLeft.getY());
        Point bottomRight =
                new Point(upperLeft.getX() + this.getWidth(), upperLeft.getY() + this.getHeight());
        Point bottomLeft = new Point(upperLeft.getX(), upperLeft.getY() + this.getHeight());
        Line top = new Line(topLeft, topRight);
        Line right = new Line(topRight, bottomRight);
        Line bottom = new Line(bottomLeft, bottomRight);
        Line left = new Line(topLeft, bottomLeft);
        // Find the intersection points between the rectangle's sides and the
        // given line.
        List<Point> allPoints = new ArrayList<Point>();

        if (top.isIntersecting(line)) {
            Point withTop = line.intersectionWith(top);
            allPoints.add(withTop);
        }
        if (bottom.isIntersecting(line)) {
            Point withBottom = line.intersectionWith(bottom);
            allPoints.add(withBottom);
        }
        if (right.isIntersecting(line)) {
            Point withRight = line.intersectionWith(right);
            allPoints.add(withRight);
        }
        if (left.isIntersecting(line)) {
            Point withLeft = line.intersectionWith(left);
            allPoints.add(withLeft);
        }

        return allPoints;
    }

    /**
     * Returns the width of the rectangle.
     * @return the width of the rectangle.
     */
// Return the width and height of the rectangle
    public double getWidth() {
        return width;
    }

    /**
     * Returns the height of the rectangle.
     * @return the height of the rectangle.
     */
    public double getHeight() {
        return height;
    }

    /**
     * Returns the upper-left point of the rectangle.
     * @return the upper-left point of the rectangle.
     */
    public Point getUpperLeft() {
        return upperLeft;
    }

    /**
     * Draws the rectangle on a given surface.
     * @param surface the surface to draw the rectangle on.
     */
    public void fillRectangle(DrawSurface surface) {
        surface.setColor(this.rectColor);
        surface.fillRectangle((int) this.getUpperLeft().getX(), (int) this.getUpperLeft().getY(),
                (int) this.getWidth(), (int) this.getHeight());
        surface.setColor(Color.black);
        surface.drawRectangle((int) this.getUpperLeft().getX(), (int) this.getUpperLeft().getY(),
                (int) this.getWidth(), (int) this.getHeight());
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
}