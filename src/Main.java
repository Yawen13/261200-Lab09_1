import oop.ocp.*;

public class Main {
    public static void main(String[] args) {
        Shape rect = new Rectangle(5.0, 4.0);
        Shape circle = new Circle(3.0);
        Shape ellipse = new Ellipse(4.0, 2.0);

        System.out.println("Rectangle Area: " + AreaCalculator.calculateArea(rect));
        System.out.println("Circle Area: " + AreaCalculator.calculateArea(circle));
        System.out.println("Ellipse Area: " + AreaCalculator.calculateArea(ellipse));
    }
}