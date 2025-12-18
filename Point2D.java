/* Ashton Chavez
 * CMSC-315
 * Programming Project 2
 * June 11, 2024
 * 
 * This class represents a 2D point and provides methods to access the coordinates and compare points.
*/

public class Point2D implements Comparable<Point2D> {
    private final double x;
    private final double y;

    // Constructor to initialize the x and y coordinates of the point
    public Point2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Return x coordinate
    public double getX() {
        return x;
    }

    // Return y coordinate
    public double getY() {
        return y;
    }

    // Checks if this point is below and to the left of another point
    public boolean isBelowAndLeftOf(Point2D other) {
        return this.x < other.x && this.y > other.y;
    }

    // compareTo method to compare points based on their x coordinates
    @Override
    public int compareTo(Point2D other) {
        return Double.compare(this.x, other.x);
    }
}