package oop.ocp;

public class Ellipse extends Shape {
    private double a;
    private double b;
    private static final double DEFAULT_AXIS = 1.0;

    public Ellipse() {
        this(DEFAULT_AXIS, DEFAULT_AXIS);
    }

    public Ellipse(double a, double b) {
        this.setA(a);
        this.setB(b);
    }

    public double getA() {
        return a;
    }

    public void setA(double a) {
        this.a = (a > 0.0) ? a : DEFAULT_AXIS;
    }

    public double getB() {
        return b;
    }

    public void setB(double b) {
        this.b = (b > 0.0) ? b : DEFAULT_AXIS;
    }

    @Override
    public double getArea() {
        return Math.PI * a * b;
    }
}