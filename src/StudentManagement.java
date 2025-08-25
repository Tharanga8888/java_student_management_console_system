import java.util.ArrayList;

public class StudentManagement {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        for (Student s : students) {
            if (s.getId() == student.getId()) {
                System.out.println("A student with ID " + student.getId() + " already exists!");
                return;
            }
        }
        students.add(student);
        System.out.println("Student added successfully!");
    }

    public void removeStudent(int id) {
        boolean removed = false;
        for (Student s : students) {
            if (s.getId() == id) {
                students.remove(s);
                System.out.println("Student removed successfully!");
                removed = true;
                break;
            }
        }
        if (!removed) {
            System.out.println("Student not found with ID: " + id);
        }
    }

    public void searchStudent(String name) {
        boolean found = false;
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                System.out.println("Found: " + s);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No student found with name: " + name);
        }
    }

    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
        } else {
            System.out.println("Student List:");
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }

    @Override
    public String toString() {
        return  "Student Management System\n" +
                "| ADD | REMOVE | SEARCH |\n" +
                "|      STUDENTS         |";
    }
}
