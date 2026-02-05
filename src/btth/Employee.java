package btth;

import java.util.Scanner;

public class Employee {
    private String empId;
    private String empName;
    private int empAge;
    private float empSalaryCoefficient; // Hệ số lương
    private float empSalaryBasic = 1300000; // Lương cơ bản
    private float empSalary; // Lương

    public Employee() {
    }

    public Employee(String empId, String empName, int empAge, float empSalaryCoefficient) {
        this.empId = empId;
        this.empName = empName;
        this.empAge = empAge;
        this.empSalaryCoefficient = empSalaryCoefficient;
    }

    //Getter
    public String getEmpId() {
        return empId;
    }
    public String getEmpName() {
        return empName;
    }
    public int getEmpAge() {
        return empAge;
    }
    public float getEmpSalaryCoefficient() {
        return empSalaryCoefficient;
    }
    public float getEmpSalary() {
        return empSalary;
    }

    //Setter
    public void setEmpId(String empId) {
        this.empId = empId;
    }
    public void setEmpName(String empName) {
        this.empName = empName;
    }
    public void setEmpAge(int empAge) {
        this.empAge = empAge;
    }
    public void setEmpSalaryCoefficient(float empSalaryCoefficient) {
        this.empSalaryCoefficient = empSalaryCoefficient;
    }

    // phương thức
    public void inputData(Scanner sc){
        do {
            System.out.printf("Nhập mã nhân viên (Exxx): ");
            this.empId = sc.nextLine();
        }while(!empId.matches("^E\\d{3}$"));

        boolean checkName = false;
        do {
            System.out.println("Nhập tên nhân viên: ");
            this.empName = sc.nextLine();
            if (empName.length() > 8 && empName.length() < 50){
                checkName = true;
            }
        }while(!checkName);

        do {
            System.out.printf("Nhập tuổi nhân viên: ");
            this.empAge = Integer.parseInt(sc.nextLine());
        }while(empAge < 18);

        do {
            System.out.printf("Nhập hệ số lương: ");
            this.empSalaryCoefficient = Float.parseFloat(sc.nextLine());
        }while(empSalaryCoefficient <= 0);
    }

    // Tính lương
    public void calSalary() {
        empSalary = empSalaryCoefficient * empSalaryBasic;
    }

    // Hiển thị
    public void displayData(){
        System.out.printf(
                "ID: %s | Name: %s | Age: %d | HSL: %.2f | Salary: %.0f%n",
                empId, empName, empAge, empSalaryCoefficient, empSalary
        );
    }
}
