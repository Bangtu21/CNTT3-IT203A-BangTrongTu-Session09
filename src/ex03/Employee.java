package ex03;

public class Employee {
    public String name;
    public float salary;

    public Employee(String name, float salary) {
        this.name = name;
        this.salary = salary;
    }

    public void display() {
        System.out.println("Tên nhân viên: " + name);
        System.out.println("Lương cơ bản: " + salary);
    }
}
