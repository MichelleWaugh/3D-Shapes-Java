# 3D-Shapes-Java
# 3D Shape Generator using JavaFX (JDK 23)

## Overview

This project is a JavaFX-based 3D Shape Generator that allows users to create and visualize 3D geometric objects interactively.

The application supports:

* Sphere Creation
* Cube Creation
* Box Creation
* Custom Color Selection
* Interactive Mouse-Based Rotation
* Real-Time 3D Rendering

The project is built using:

* Java JDK 23
* JavaFX 17
* Maven
* IntelliJ IDEA

---

# Features

## 1. 3D Shape Generation

Users can create the following shapes:

### Sphere

Input:

* Radius

Output:

* 3D Sphere

### Cube

Input:

* Side Length

Output:

* 3D Cube

### Box

Input:

* Length
* Width
* Height

Output:

* 3D Rectangular Box

---

## 2. Custom Color Selection

Supported Colors:

* Red
* Green
* Blue
* Yellow
* Black
* White

The selected color is applied using JavaFX's:

```java
PhongMaterial
```

for realistic 3D rendering.

---

## 3. Interactive Rotation

The generated shape can be rotated using mouse drag events.

### Horizontal Drag

Rotates along the Y-Axis.

### Vertical Drag

Rotates along the X-Axis.

This allows users to inspect the object from different angles.

---

## 4. Error Handling

The application validates:

* Shape Name
* Color Name

Invalid input displays an alert dialog.

---

# Technologies Used

| Technology    | Purpose                  |
| ------------- | ------------------------ |
| Java 23       | Programming Language     |
| JavaFX 17     | GUI and 3D Rendering     |
| Maven         | Dependency Management    |
| IntelliJ IDEA | Development Environment  |
| FXGL          | JavaFX Support Library   |
| ControlsFX    | Enhanced JavaFX Controls |

---

# Project Structure
``` text
Project/
│
├── pom.xml
│
├── src/
│   └── main/
│       ├── java/
│       │   ├── module-info.java
│       │   │
│       │   └── com/example/project/
│       │       ├── HelloApplication.java
│       │       └── HelloController.java
│       │
│       └── resources/
│           └── com/example/project/
│               └── hello-view.fxml
│
├── .idea/
├── target/
│
└── README.md
```
---

# Maven Dependencies

The project uses:

* javafx-controls
* javafx-fxml
* javafx-media
* controlsfx
* fxgl

Configured inside:

```text
pom.xml
```

---

# How the Application Works

## User Input

The application requests:

```text
Shape Name
Color
Dimensions
```

Example:

```text
Enter shape name:
sphere

Enter color:
blue

Enter radius:
100
```

---

## Shape Creation

### Sphere

```java
new Sphere(radius)
```

---

### Cube

```java
new Box(side, side, side)
```

---

### Box

```java
new Box(length, width, height)
```

---

## Material Assignment

The selected color is applied:

```java
shape.setMaterial(
    new PhongMaterial(color)
);
```

---

## Mouse Rotation

When the mouse is dragged:

```java
setOnMouseDragged(...)
```

Rotation values are updated.

### X Axis Rotation

```java
angleX += deltaY * 0.1;
```

### Y Axis Rotation

```java
angleY += deltaX * 0.1;
```

This creates smooth interactive movement.

---

# Supported Inputs

## Shapes

```text
sphere
cube
box
```

---

## Colors

```text
red
green
blue
yellow
black
white
```

---

# Example Runs

## Example 1

Input:

```text
Shape: sphere
Color: red
Radius: 80
```

Output:

```text
Red 3D Sphere
```

---

## Example 2

Input:

```text
Shape: cube
Color: green
Side: 150
```

Output:

```text
Green 3D Cube
```

---

## Example 3

Input:

```text
Shape: box
Color: blue
Length: 200
Width: 100
Height: 50
```

Output:

```text
Blue 3D Box
```

---

# Learning Concepts Covered

This project demonstrates:

* JavaFX Application Development
* Java Modules
* Maven Build Management
* 3D Graphics Rendering
* Event Handling
* Mouse Interaction
* Scene Graph Management
* JavaFX Materials and Lighting
* Object-Oriented Programming

---

# Future Enhancements

Possible improvements include:

* GUI Form Inputs
* Shape Selection Menu
* Rotation Sliders
* Zoom In / Zoom Out
* Multiple Shapes
* Lighting Controls
* Texture Mapping
* STL Export
* OBJ Export
* Shape Animation

---

# Requirements

* JDK 23
* JavaFX SDK 17+
* Maven 3.9+
* IntelliJ IDEA

---

# Run Command

```bash
mvn clean javafx:run
```

---

## How to Create This Project in IntelliJ IDEA (JDK 23 + JavaFX)
Step 1: Install JDK 23

Download JDK 23 from:

Oracle JDK Downloads

or

Eclipse Temurin JDK Downloads

Verify installation:

java --version

Expected:

java 23

Step 2: Install IntelliJ IDEA

Download:

IntelliJ IDEA Community Edition

Install and launch.

Step 3: Create a New Maven Project
Open IntelliJ.
Click: New Project
Select: Maven
Choose: JDK 23
Click:
Next → Create

Step 4: Configure Maven

Replace the generated pom.xml with your provided pom.xml.

Maven automatically downloads:

JavaFX
ControlsFX
FXGL

Wait for:

Maven Sync Completed

Step 5: Create Package Structure

Inside:

src/main/java

Create package:

com.example.project

Step 6: Create HelloApplication.java

Inside:

com.example.project

Create:

HelloApplication.java

Paste your JavaFX code.

Step 7: Create module-info.java

Inside:

src/main/java

Create:

module-info.java

Paste:

module com.example.project {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.almasb.fxgl.all;

    opens com.example.project to javafx.fxml;
    exports com.example.project;
}

Step 8: Download JavaFX SDK (Optional Manual Setup)

# If Maven is not being used, download JavaFX SDK:

JavaFX SDK Downloads

Extract:

javafx-sdk-17

Example:

C:\JavaFX\javafx-sdk-17
Step 9: Configure JavaFX in IntelliJ (Manual Method)

Go to:

File → Project Structure

Select: Libraries

Click: +

Choose: Java

Navigate to: javafx-sdk-17/lib

Add all JAR files.

Apply changes.

Step 10: Create Run Configuration

Go to:

Run → Edit Configurations

Add:

Application

Main Class:

com.example.project.HelloApplication

VM Options:

--module-path "C:\JavaFX\javafx-sdk-17\lib" --add-modules javafx.controls,javafx.fxml

(Adjust the path according to your installation.)

Step 11: Run Using Maven

Open Terminal:

mvn clean javafx:run

or click:

Run ▶

inside IntelliJ.

Expected Output

Console Example:

Enter the shape name:
sphere

Enter the color:
blue

Enter radius:
100

Application Window:

Blue 3D Sphere displayed.
Drag mouse horizontally → rotate on Y-axis.
Drag mouse vertically → rotate on X-axis.
Interactive real-time 3D visualization.


## Additional Files
HelloController.java
package com.example.project;

public class HelloController {
}

Purpose:

Generated automatically by IntelliJ when creating a JavaFX project.
Intended to handle UI events from FXML files.
Currently not used in the application.
Can be expanded in future versions if the application is converted from console input to a full JavaFX GUI.

hello-view.fxml

Purpose:

Default JavaFX layout file generated by IntelliJ.
Not currently used because the application creates the user interface programmatically in HelloApplication.java.
Can be used later for:
Buttons
Text Fields
Color Pickers
Shape Selection Menus

module-info.java

Defines Java Module dependencies:

module com.example.project {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.almasb.fxgl.all;

    opens com.example.project to javafx.fxml;
    exports com.example.project;
}

Responsibilities:

Exports application package.
Enables JavaFX reflection access.
Loads JavaFX modules.

# Author
Michelle Waugh.

Only made this for educational purposes.
JavaFX 3D Shape Generator

Version: 1.0
