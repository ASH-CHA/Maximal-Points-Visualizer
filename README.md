# Maximal Points Visualizer

## Description

**Maximal Points Visualizer** is a JavaFX application that reads a set of 2D points from a file and visually displays them on a coordinate pane. The program identifies and highlights the **maximal points**—points that are not dominated by any other point—and connects them in sorted order.

A point is considered *maximal* if **no other point lies both to the right (greater x-value) and below (smaller y-value)** of it. The application also allows users to dynamically add or remove points using mouse interactions, automatically recalculating and redrawing the maximal points in real time.

---

## How It Works

### 1. Loading Points from a File

* At startup, the program reads point coordinates from `points.txt`.
* Each pair of numbers represents an `(x, y)` coordinate.
* Points are stored as `Point2D` objects in an `ArrayList`.

### 2. Displaying Points

* All points are drawn as small circles on a JavaFX pane.
* The pane size is set to 500 × 500 pixels.

### 3. Finding Maximal Points

* For each point, the program checks whether another point exists that is both:

  * To the right (higher x-value)
  * Below (lower y-value)
* If no such point exists, the point is considered **maximal**.
* Maximal points are sorted by x-coordinate and connected using straight lines.

### 4. Interactive Mouse Controls

* **Left mouse click:** Adds a new point at the clicked location.
* **Right mouse click:** Removes a point at the clicked location (if it exists).
* After every interaction, the maximal points are recalculated and redrawn automatically.

---

## Program Structure

### `MaximalPointsApp.java`

* Main JavaFX application class
* Reads points from `points.txt`
* Sets up the JavaFX scene and stage

### `MaximalPointsPane.java`

* Extends `Pane`
* Handles drawing points and lines
* Detects mouse input for adding/removing points
* Computes maximal points

### `Point2D.java`

* Represents a 2D point
* Stores x and y coordinates
* Implements `Comparable` for sorting by x-value

---

## How to Run

1. Ensure JavaFX is properly configured on your system.
2. Place `points.txt` in the same directory as the source files.
3. Compile all files:

   ```bash
   javac MaximalPointsApp.java MaximalPointsPane.java Point2D.java
   ```
4. Run the application:

   ```bash
   java MaximalPointsApp
   ```
5. Interact with the window using mouse clicks to modify points dynamically.
