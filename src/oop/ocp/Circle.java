package oop.ocp;

public class Circle extends Shape {
    private double radius;
    private static final double DEFAULT_RADIUS = 1.0;

    public Circle(double radius) {
        this.setRadius(radius);
    }

    public Circle() {
        this(DEFAULT_RADIUS);
    }

    public void setRadius(double radius) {
        if (radius > 0.0)
            this.radius = radius;
        else
            this.radius = DEFAULT_RADIUS;
    }

    @Override
    public double getArea(){
        return radius * radius * Math.PI;
    }

}
