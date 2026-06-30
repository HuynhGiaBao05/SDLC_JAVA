import java.util.*;

// Lớp Student đại diện cho một sinh viên với các thông tin cơ bản 3 thuoc tinh
class Student {
    private String id; // Mã sinh viên
    private String name; // Tên sinh viên
    private double score; // Điểm số sinh viên
    private String rank; // Xếp hạng của sinh viên

    // Constructor khởi tạo đối tượng sinh viên
    public Student(String id, String name, double score) {
        this.id = id;
        this.name = name;
        this.score = score;
        this.rank = calculateRank(score); // Tính toán xếp hạng khi khởi tạo
    }

    // Getter để lấy thông tin sinh viên
    public String getId() { return id; }
    public String getName() { return name; }
    public double getScore() { return score; }
    public String getRank() { return rank; }

    // Setter để cập nhật điểm số và xếp hạng
    public void setScore(double score) {
        this.score = score;
        this.rank = calculateRank(score); // Cập nhật lại xếp hạng khi điểm thay đổi
    }

    // Phương thức tính xếp hạng theo điểm
    private String calculateRank(double score) {
        if (score < 5.0) {
            return "Fail";
        } else if (score < 6.5) {
            return "Medium";
        } else if (score < 7.5) {
            return "Good";
        } else if (score <= 9.0) {
            return "Very Good";
        } else {
            return "Excellent";
        }
    }

    // Hiển thị thông tin sinh viên dưới dạng chuỗi
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Score: " + score + ", Rank: " + rank;
    }
}

// Lớp StudentManager quản lý danh sách sinh viên và các thao tác liên quan
class StudentManager {
    private List<Student> students = new LinkedList<>(); // Danh sách sinh viên de luu tru sử dụng LinkedList

    // Kiểm tra danh sách có rỗng không
    public boolean isEmpty() {
        return students.isEmpty();
    }

    // Kiểm tra xem ID có tồn tại không
    private boolean isIdExist(String id) {
        return students.stream().anyMatch(s -> s.getId().equals(id));
    }

    // Thêm sinh viên vào danh sách (tránh trùng ID)
    public void addStudent(Scanner scanner) {
        String id;//yc nhap id,check loi
        do {
            id = Main.getValidId(scanner);
            if (isIdExist(id)) {//check id co k
                System.out.println("Student ID already exists! Please enter a different ID.");
            }
        } while (isIdExist(id));

        String name = Main.getValidName(scanner);
        double score = Main.getValidScore(scanner);
        students.add(new Student(id, name, score));

        System.out.println("Student added successfully!");
        System.out.println("\nPress Enter to return to the main menu...");
        scanner.nextLine(); // Dừng lại để người dùng nhấn Enter
    }

    // Xóa sinh viên theo ID hoặc tên
    public void removeStudent(String identifier, Scanner scanner) {
        if (isEmpty()) {//check co sv trong k
            System.out.println("No students available to remove.");
            return;
        }
        if (students.removeIf(s -> s.getId().equals(identifier) || s.getName().equalsIgnoreCase(identifier))) {//tìm và xoa
            System.out.println("Student removed successfully!");
        } else {
            System.out.println("Student not found!");
        }
        System.out.println("\nPress Enter to return to the main menu...");
        scanner.nextLine();
    }

    // Cập nhật điểm số của sinh viên dựa trên ID
    public void updateStudentScore(String id, double newScore, Scanner scanner) {
        if (isEmpty()) {//check rỗng
            System.out.println("No students available to update.");
            return;
        }
        if (newScore < 0 || newScore > 10) {
            System.out.println("Invalid score! Score must be between 0 and 10.");
            return;
        }
        for (Student s : students) {
            if (s.getId().equals(id)) {
                s.setScore(newScore);
                System.out.println("Score updated successfully!");
                System.out.println("\nPress Enter to return to the main menu...");
                scanner.nextLine();
                return;
            }
        }
        System.out.println("Student not found!");
        System.out.println("\nPress Enter to return to the main menu...");
        scanner.nextLine();
    }

    // Hiển thị danh sách sinh viên theo thứ tự xếp hạng
    public void displayStudents(Scanner scanner) {
        if (isEmpty()) {
            System.out.println("No students available to display.");
        } else {
            students.sort((a, b) -> Double.compare(b.getScore(), a.getScore()));
            System.out.println("\nStudent Ranking:");
            int rank = 1;
            for (Student s : students) {
                System.out.println(rank + ". " + s);
                rank++;
            }
        }
        System.out.println("\nPress Enter to return to the main menu...");
        scanner.nextLine(); // Dừng lại để người dùng nhấn Enter
    }

    // Tìm kiếm sinh viên theo ID hoặc tên
    public void searchStudent(String identifier, Scanner scanner) {
        if (isEmpty()) {
            System.out.println("No students available to search.");
            return;
        }

        // Tìm sinh viên theo ID hoặc tên
        for  (Student s : students) {
            if (s.getId().equals(identifier) || s.getName().equalsIgnoreCase(identifier)) {//ss id nhap so vs ds
                System.out.println("Student found: " + s);
                System.out.println("\nPress Enter to return to the main menu...");
                scanner.nextLine();
                return;
            }
        }
        System.out.println("Student not found!");
        System.out.println("\nPress Enter to return to the main menu...");
        scanner.nextLine();
    }
    // Sắp xếp sinh viên bằng Bubble Sort theo điểm số
    public void bubbleSortStudents() {
        int n = students.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (students.get(j).getScore() < students.get(j + 1).getScore()) {
                    // Hoán đổi sinh viên j và j + 1
                    Student temp = students.get(j);
                    students.set(j, students.get(j + 1));
                    students.set(j + 1, temp);
                }
            }
        }
        System.out.println("Show student rankings");
    }
}

// Lớp Main để chạy chương trình
public class Main {
    public static double getValidScore(Scanner scanner) {
        while (true) {
            try {
                System.out.print("Enter Student Score (0-10): ");
                double score = Double.parseDouble(scanner.nextLine());
                if (score < 0 || score > 10) {
                    System.out.println("Invalid score! Score must be between 0 and 10.");
                } else {
                    return score;

                }
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a valid number between 0 and 10.");
            }
        }
    }

    public static String getValidId(Scanner scanner) {
        while (true) {
            System.out.print("Enter Student ID (must contain both letters and numbers): ");
            String id = scanner.nextLine();
            if (id.matches("^(?=.*[a-zA-Z])(?=.*\\d)[a-zA-Z0-9]+$")) {
                return id;
            } else {
                System.out.println("Invalid ID! The ID must contain both letters and numbers.");
            }
        }
    }

    public static String getValidName(Scanner scanner) {
        while (true) {
            System.out.print("Enter Student Name: ");
            String name = scanner.nextLine();
            if (name.matches("^[\\p{L} ]+$")) {
                return name;
            } else {
                System.out.println("Invalid name! Name must contain only letters and spaces.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);//rao doi tuong scane đẻ nhâpj tư phim
        StudentManager manager = new StudentManager();//tao doi tg qlsv de ql danh sach sv

        while (true) {
            System.out.println("\nOptions:");
            System.out.println("1. Add Student");
            System.out.println("2. Show Students");
            System.out.println("3. Update Student Score");
            System.out.println("4. Delete Student");
            System.out.println("5. Search Student");
            System.out.println("6. Show student rankings");
            System.out.println("7. Exit");
            System.out.print("Choose an option (1-7): ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    manager.addStudent(scanner);
                    break;
                case "2":
                    manager.displayStudents(scanner);
                    break;
                case "3":
                    System.out.print("Enter Student ID to update score: ");
                    String id = scanner.nextLine();
                    double newScore = getValidScore(scanner);
                    manager.updateStudentScore(id, newScore, scanner);
                    break;
                case "4":
                    System.out.print("Enter Student ID or Name to remove: ");
                    manager.removeStudent(scanner.nextLine(), scanner);
                    break;
                case "5":
                    System.out.print("Enter Student ID or Name to search: ");
                    String searchIdOrName = scanner.nextLine();
                    manager.searchStudent(searchIdOrName, scanner);  // Tìm kiếm sinh viên
                    break;
                case "6":
                    manager.bubbleSortStudents(); // Gọi phương thức Bubble Sort
                    manager.displayStudents(scanner); // Hiển thị danh sách sau khi sắp xếp
                    break;
                case "7":
                    System.out.println("Exiting program...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option! Please enter 1-7.");
            }
        }
    }
}
