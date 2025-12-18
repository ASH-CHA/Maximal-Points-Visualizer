/* Ashton Chavez
 * CMSC-315
 * Programming Project 2
 * June 11, 2024
 * 
 * This class extends the Pane class, manages points, handles mouse events, 
 * and finds and displays maximal points.
*/

import javafx.scene.layout.Pane;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.Collections;

public class MaximalPointsPane extends Pane {
    private final ArrayList<Point2D> points;

    // Constructor to initialize the pane with a list of points
    public MaximalPointsPane(ArrayList<Point2D> points) {
        this.points = points;
        setPrefSize(500, 500); // Set the preferred size of the pane
        drawPointsAndLines();  // Draw the initial set of points and lines
        setOnMouseClicked(this::handleMouseClick); // Set up the mouse click event handler
    }

    // Event handler to handle mouse clicks for adding/removing points
    private void handleMouseClick(MouseEvent event) {
        double x = event.getX();
        double y = event.getY();

        if (event.getButton() == MouseButton.PRIMARY) {
            points.add(new Point2D(x, y)); // Add point on left click
        } else if (event.getButton() == MouseButton.SECONDARY) {
            points.removeIf(p -> p.getX() == x && p.getY() == y); // Remove point on right click
        }

        drawPointsAndLines(); // Recompute and redraw the points and lines
    }

    // Method to draw the points and connect the maximal points with lines
    private void drawPointsAndLines() {
        getChildren().clear(); // Clear the pane

        // Draw each point as a red circle
        for (Point2D point : points) {
            Circle circle = new Circle(point.getX(), point.getY(), 3, Color.BLACK);
            getChildren().add(circle);
        }

        // Find and sort the maximal points
        ArrayList<Point2D> maximalPoints = findMaximalPoints();
        Collections.sort(maximalPoints);

        // Draw lines connecting the sorted maximal points
        for (int i = 0; i < maximalPoints.size() - 1; i++) {
            Point2D p1 = maximalPoints.get(i);
            Point2D p2 = maximalPoints.get(i + 1);
            Line line = new Line(p1.getX(), p1.getY(), p2.getX(), p2.getY());
            getChildren().add(line);
        }
    }

    // Method to find the set of maximal points
    private ArrayList<Point2D> findMaximalPoints() {
        ArrayList<Point2D> maximalPoints = new ArrayList<>();
        for (Point2D point : points) {
            boolean isMaximal = true;
            for (Point2D other : points) {
                if (other.getX() > point.getX() && other.getY() < point.getY()) {
                    isMaximal = false; // Point is not maximal if another point is both above and to the right
                    break;
                }
            }
            if (isMaximal) {
                maximalPoints.add(point); // Add point to maximal points if it's maximal
            }
        }
        return maximalPoints;
    }
}