import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String mssv;
    String name;
    double gpa;

    public Student(String mssv, String name, double gpa) {
        this.mssv = mssv;
        this.name = name;
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return "MSSV: " + mssv + " | Tên: " + name + " | GPA: " + gpa;
    }
}

public class StudentManager {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- MENU QUẢN LÝ ---");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Tìm kiếm sinh viên theo tên");
            System.out.println("4. Xóa sinh viên theo MSSV");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");
            
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                choice = -1; // Xử lý nếu người dùng nhập chữ thay vì số
            }

            switch (choice) {
                case 1:
                    System.out.print("Nhập MSSV: ");
                    String mssv = scanner.nextLine();
                    System.out.print("Nhập Tên: ");
                    String name = scanner.nextLine();
                    System.out.print("Nhập GPA: ");
                    double gpa = Double.parseDouble(scanner.nextLine());
                    students.add(new Student(mssv, name, gpa));
                    System.out.println("=> Đã thêm thành công!");
                    break;
                case 2:
                    System.out.println("\n--- DANH SÁCH SINH VIÊN ---");
                    if (students.isEmpty()) System.out.println("Danh sách trống.");
                    for (Student s : students) System.out.println(s);
                    break;
                case 3:
                    System.out.print("Nhập tên cần tìm: ");
                    String searchName = scanner.nextLine().toLowerCase();
                    boolean found = false;
                    for (Student s : students) {
                        if (s.name.toLowerCase().contains(searchName)) {
                            System.out.println(s);
                            found = true;
                        }
                    }
                    if (!found) System.out.println("=> Không tìm thấy sinh viên.");
                    break;
                case 4:
                    System.out.print("Nhập MSSV cần xóa: ");
                    String deleteId = scanner.nextLine();
                    if (students.removeIf(s -> s.mssv.equals(deleteId))) {
                        System.out.println("=> Đã xóa thành công!");
                    } else {
                        System.out.println("=> Không tìm thấy MSSV này.");
                    }
                    break;
                case 0:
                    System.out.println("Đang thoát chương trình...");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng nhập lại!");
            }
        } while (choice != 0);
        
        scanner.close();
    }
}