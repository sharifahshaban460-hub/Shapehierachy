/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author EL-Tx
 */

public class Main {

    public static void printAreas(Shape[] shapes) {

        for (Shape s : shapes) {

            System.out.println(
                    s + " Area = " +
                    s.getArea());
        }
    }

    public static Shape largest(Shape[] shapes) {

        Shape largest = shapes[0];

        for (Shape s : shapes) {

            if (s.getArea() >
                largest.getArea()) {

                largest = s;
            }
        }

        return largest;
    }

    public static void main(String[] args) {

        try {

            Shape[] shapes = {

                new Circle(5, "Red", true),

                new Rectangle(4, 6,
                        "Blue", false),

                new Triangle(3, 4, 5,
                        "Green", true)
            };

            printAreas(shapes);

            System.out.println();

            System.out.println(
                    "Largest Shape: "
                            + largest(shapes));

            System.out.println();

            Triangle t =
                    new Triangle(1, 2, 10,
                            "Black", true);

        } catch (InvalidShapeException e) {

            System.out.println(
                    "Exception Caught: "
                            + e.getMessage());
        }
    }
}
