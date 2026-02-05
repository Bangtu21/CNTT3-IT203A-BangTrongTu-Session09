package btth;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("""
                    =====MENU=====
                    1. Nhập thông tin nhân viên
                    2. Nhập thông tin quản lý
                    3. Tính lương nhân viên và quản lý
                    4. Hiển thị thông tin các nhân viên và quản lý
                    5. Sắp xếp các nhân sự theo lương giảm dần
                    6. Tính số lượng nhân viên và quản lý
                    7. Tìm kiếm nhân sự theo tên
                    8. Thoát
                    """);
            System.out.printf("Chức năng: ");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    // nhập nhân viên
                    break;
                case 2:
                    // nhập quản lý
                    break;
                case 3:
                    // tính lương
                    break;
                case 4:
                    // hiển thị
                    break;
                case 5:
                    // sắp xếp
                    break;
                case 6:
                    // đếm số lượng
                    break;
                case 7:
                    // tìm theo tên
                    break;
                case 8:
                    System.out.println("Thoát chương trình!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }while(choice!=8);
    }
}
