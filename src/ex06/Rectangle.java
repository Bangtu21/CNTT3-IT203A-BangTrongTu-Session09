package ex06;

public class Rectangle extends Shape{
    public double width;
    public double height;

    // Hình chữ nhật
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // Hình vuông
    public Rectangle(double side) {
        this.width = side;
        this.height = side;
    }

    @Override
    public double calculateArea() {
        return width * height;
    }

    @Override
    public String toString() {
        if (width == height) {
            return "Hình vuông ("+width+"x"+width+")";
        }
        return "Hình chữ nhật ("+width+"x"+height+")";
    }
}
