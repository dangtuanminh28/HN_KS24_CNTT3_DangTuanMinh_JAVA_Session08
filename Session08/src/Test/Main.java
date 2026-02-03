package Test;

import java.util.Scanner;

public class Main {
    static Student[] list;
    static int n = 0;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== QUẢN LÝ ĐIỂM SINH VIÊN =====");
            System.out.println("1. Nhập danh sách sinh viên");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Tìm kiếm theo Học lực");
            System.out.println("4. Sắp xếp điểm giảm dần");
            System.out.println("5. Thoát");
            System.out.print("Chọn chức năng: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Nhập số lượng sinh viên: ");
                    n = sc.nextInt();
                    sc.nextLine();
                    list = new Student[n];
                    addList();
                    break;
                case 2:
                    showList();
                    break;
                case 3:
                    searchByRank();
                    break;
                case 4:
                    sortList();
                    break;
                case 5:
                    System.out.println("Thoát chương trình!");
                    break;
                default:
                    System.out.println("Vui lòng chọn từ 1-5!");
            }
        } while (choice != 5);
    }

    public static void addList() {
        for (int i = 0; i < n; i++) {
            System.out.println("Sinh viên thứ " + (i + 1));
            String id;
            while (true) {
                System.out.print("Mã SV (bắt đầu bằng SV): ");
                id = sc.nextLine();
                if (id.startsWith("SV")) {
                    break;
                }
                System.err.println("Mã phải bắt đầu bằng SV.");
            }
            System.out.print("Tên: ");
            String name = sc.nextLine();
            System.out.print("Điểm: ");
            double score = sc.nextDouble();
            sc.nextLine();
            list[i] = new Student(id, name, score);
        }
    }

    public static void showList() {
        if (list == null || n == 0) {
            System.out.println("Danh sách trống!");
            return;
        }
        for (int i = 0; i < n; i++) {
            System.out.println(list[i].toString());
        }
    }

    public static void searchByRank() {
        System.out.print("Nhập học lực cần tìm: ");
        String key = sc.nextLine();
        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (list[i].getRank().toLowerCase().equals(key.toLowerCase())) {
                System.out.println(list[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy sinh viên: " + key);
        }
    }

    public static void sortList() {

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (list[j].getScore() < list[j + 1].getScore()) {
                    Student temp = list[j];
                    list[j] = list[j + 1];
                    list[j + 1] = temp;
                }
            }
        }
        System.out.println("Đã sắp xếp xong!");
    }
}
//
//