package MiniTest;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner sc = new Scanner(System.in);
        int d;

        do {
            System.out.println("\n===== QUẢN LÝ SINH VIÊN =====");
            System.out.println("1. Thêm sinh viên mới");
            System.out.println("2. Hiển thị tất cả sinh viên");
            System.out.println("3. Tìm kiếm sinh viên theo ID");
            System.out.println("4. Cập nhật sinh viên");
            System.out.println("5. Xóa sinh viên");
            System.out.println("6. Sắp xếp theo ĐTB giảm dần");
            System.out.println("9. Thoát");
            System.out.print("Chọn chức năng: ");
            d = sc.nextInt();
            sc.nextLine(); // Clear buffer

            switch (d) {
                case 1:
                    System.out.print("Nhập mã SV: "); String id = sc.nextLine();
                    System.out.print("Nhập tên: "); String name = sc.nextLine();
                    System.out.print("Nhập tuổi: "); int age = sc.nextInt();
                    System.out.print("Điểm Toán, Lý, Hóa: ");
                    double m = sc.nextDouble(), p = sc.nextDouble(), c = sc.nextDouble();

                    if (manager.addStudent(new Student(id, name, age, "Nam", m, p, c)))
                        System.out.println("Thành công!");
                    else System.out.println("Lỗi: Trùng mã SV!");
                    break;
                case 2:
                    manager.showAll();
                    break;
                case 3:
                    System.out.print("Nhập mã cần tìm: ");
                    Student s = manager.findById(sc.nextLine());
                    if (s != null) s.displayRow();
                    else System.out.println("Không thấy!");
                    break;
                case 5:
                    System.out.print("Nhập mã cần xóa: ");
                    manager.deleteById(sc.nextLine());
                    System.out.println("Đã thực hiện xóa.");
                    break;
                case 6:
                    manager.sortByAvgScore();
                    System.out.println("Đã sắp xếp.");
                    manager.showAll();
                    break;
                case 9:
                    System.out.println("Tạm biệt!");
                    break;
                default:
                    System.out.println("Chọn sai!");
            }
        } while (d != 9);
    }
}
