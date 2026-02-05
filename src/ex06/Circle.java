package ex06;

public class Circle extends Shape{
    public double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public String toString() {
        return "Hình tròn (" +
                "r=" + radius +
                ')';
    }
}
