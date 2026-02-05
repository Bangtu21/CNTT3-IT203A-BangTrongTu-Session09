package ex01;

public class Student extends Person {
    public int id;
    public double scoreAvg;

    public Student(String name, int age, int id, double scoreAvg) {
        super(name, age);
        this.id = id;
        this.scoreAvg = scoreAvg;
    }

    @Override
    public void display() {
        super.display();
        System.out.printf("Mã SV: %d | Điểm trung bình: %.2f\n", id, scoreAvg);
    }
}
