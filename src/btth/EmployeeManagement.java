package btth;

import java.util.Scanner;

public class EmployeeManagement {
    public static Employee[] arrEmployees = new Employee[100];
    public static int currentIndex = 0;

    public static void addEmployee(Scanner sc){
        arrEmployees[currentIndex] = new Employee();
        arrEmployees[currentIndex].inputData(sc);
        currentIndex++;
    }

    public void addManager(Scanner sc){
        arrEmployees[currentIndex] = new Manager();
        //arrEmployees[currentIndex].inputManager(sc);
        currentIndex++;
    }
}
