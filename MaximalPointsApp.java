/* Ashton Chavez
 * CMSC-315
 * Programming Project 2
 * June 11, 2024
 * 
 * This class defines the main application, reads points from a file, and sets up the JavaFX scene.
*/

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class MaximalPointsApp extends Application {
    @Override
    public void start(Stage primaryStage) {
        ArrayList<Point2D> points = readPointsFromFile("points.txt"); // Read points from file
        MaximalPointsPane pane = new MaximalPointsPane(points); // Create the pane with the points
        Scene scene = new Scene(pane); // Create the scene with the pane

        primaryStage.setTitle("Programming Project 2"); // Set the title of the window
        primaryStage.setScene(scene); // Set the scene to the stage
        primaryStage.show(); // Show the stage
    }

    // Method to read points from a file
    private ArrayList<Point2D> readPointsFromFile(String filename) {
        ArrayList<Point2D> points = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File(filename))) {
            while (scanner.hasNextDouble()) {
                double x = scanner.nextDouble();
                double y = scanner.nextDouble();
                points.add(new Point2D(x, y)); // Add each point to the list
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace(); // Print the stack trace if the file is not found
        }
        return points; // Return the list of points
    }

    public static void main(String[] args) {
        launch(args); // Launch the application
    }
}