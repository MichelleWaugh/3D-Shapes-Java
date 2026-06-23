package com.example.project;

import javafx.application.Application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Box;
import javafx.scene.shape.Sphere;
import javafx.scene.paint.PhongMaterial;
import javafx.stage.Stage;
import javafx.scene.input.MouseEvent;
import java.util.Scanner;

public class HelloApplication extends Application {

    private double initialX, initialY;
    private double angleX = 0, angleY = 0;

    @Override
    public void start(Stage primaryStage) {
        // Create a StackPane to hold the 3D shape
        StackPane root = new StackPane();

        // Ask the user for input (Shape name, dimensions, and color)
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the shape name (sphere, cube, box): ");
        String shapeName = scanner.nextLine().toLowerCase();

        System.out.println("Enter the color of the shape (e.g., red, green, blue): ");
        String colorInput = scanner.nextLine().toLowerCase();
        Color color = getColor(colorInput);

        double size1 = 0, size2 = 0, size3 = 0;
        Object shape;

        if (shapeName.equals("sphere")) {
            System.out.println("Enter the radius of the sphere: ");
            size1 = scanner.nextDouble();
            shape = new Sphere(size1);
        } else if (shapeName.equals("cube")) {
            System.out.println("Enter the side length of the cube: ");
            size1 = scanner.nextDouble();
            shape = new Box(size1, size1, size1);
        } else if (shapeName.equals("box")) {
            System.out.println("Enter the length of the box: ");
            size1 = scanner.nextDouble();
            System.out.println("Enter the width of the box: ");
            size2 = scanner.nextDouble();
            System.out.println("Enter the height of the box: ");
            size3 = scanner.nextDouble();
            shape = new Box(size1, size2, size3);
        } else {
            shape = null;
            showAlert("Invalid shape name", "Please enter a valid shape name (sphere, cube, or box).");
            System.exit(1);
        }

        // Set material color to the shape
        if (shape instanceof Sphere) {
            ((Sphere) shape).setMaterial(new PhongMaterial(color));
        } else if (shape instanceof Box) {
            ((Box) shape).setMaterial(new PhongMaterial(color));
        }

        root.getChildren().add((javafx.scene.Node) shape);

        // Add Mouse event for interactivity
        root.setOnMousePressed((MouseEvent event) -> {
            initialX = event.getSceneX();
            initialY = event.getSceneY();
        });

        root.setOnMouseDragged((MouseEvent event) -> {
            double deltaX = event.getSceneX() - initialX;
            double deltaY = event.getSceneY() - initialY;

            angleX += deltaY * 0.1;  // Adjust rotation speed for X-axis
            angleY += deltaX * 0.1;  // Adjust rotation speed for Y-axis

            // Apply rotation to the shape
            if (shape instanceof Sphere) {
                ((Sphere) shape).setRotate(angleY);  // Rotate around Y-axis
                ((Sphere) shape).setRotationAxis(javafx.geometry.Point3D.ZERO.add(1, 0, 0)); // Rotate around X-axis
            } else if (shape instanceof Box) {
                ((Box) shape).setRotate(angleY);  // Rotate around Y-axis
                ((Box) shape).setRotationAxis(javafx.geometry.Point3D.ZERO.add(1, 0, 0)); // Rotate around X-axis
            }

            // Update the initial mouse positions for the next drag
            initialX = event.getSceneX();
            initialY = event.getSceneY();
        });

        // Create the scene
        Scene scene = new Scene(root, 800, 600, true); // Enable depth buffer for 3D rendering
        primaryStage.setTitle("3D Shape Generator");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Method to convert color name to JavaFX Color
    private Color getColor(String colorInput) {
        switch (colorInput) {
            case "red":
                return Color.RED;
            case "green":
                return Color.GREEN;
            case "blue":
                return Color.BLUE;
            case "yellow":
                return Color.YELLOW;
            case "black":
                return Color.BLACK;
            case "white":
                return Color.WHITE;
            default:
                showAlert("Invalid color", "Please enter a valid color (e.g., red, green, blue).");
                System.exit(1);
                return Color.BLACK;
        }
    }

    // Method to display alert for errors
    private void showAlert(String title, String message) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

