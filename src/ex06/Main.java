package ex06;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Shape> shapes = new ArrayList<>();
        shapes.add(new Circle(5));
        shapes.add(new Rectangle(3, 4));
        shapes.add(new Rectangle(6)); // hình vuông

        double totalArea = 0;
        int index = 1;

        System.out.printf("Kết quả tính toán hình học:\n");

        for (Shape s : shapes) {
            double area = s.calculateArea();
            totalArea += area;

            System.out.printf(
                    "%d. %s - Diện tích: %.2f\n",
                    index, s, area
            );
            index++;
        }

        System.out.printf("=> Tổng diện tích các hình: %.2f\n", totalArea);
    }
}
