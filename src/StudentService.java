import java.util.ArrayList;
import java.util.Scanner;

public class StudentService {

    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {

        for (Student s : students) {
            if (s.getId() == student.getId()) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        students.add(student);
        System.out.println("Student added successfully!");
    }

    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student student : students) {

            Person person = student;   // Upcasting (Polymorphism)
            person.displayDetails();
        }
    }

    // Method Overloading
    public void searchStudent(int id) {

        for (Student student : students) {

            if (student.getId() == id) {

                Person person = student;
                person.displayDetails();
                return;
            }
        }

        System.out.println("Student not found.");
    }

    // Overloaded Method
    public void searchStudent(String name) {

        for (Student student : students) {

            if (student.getName().equalsIgnoreCase(name)) {

                Person person = student;
                person.displayDetails();
                return;
            }
        }

        System.out.println("Student not found.");
    }

    public void deleteStudent(int id) {

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).getId() == id) {

                students.remove(i);
                System.out.println("Student deleted successfully!");
                return;
            }
        }

        System.out.println("Student not found.");
    }

    public void updateStudent(int id, int choice, Scanner sc) {

        for (Student student : students) {

            if (student.getId() == id) {

                switch (choice) {

                    case 1:
                        System.out.print("Enter New Name: ");
                        String newName = sc.nextLine();
                        student.setName(newName);
                        break;

                    case 2:
                        System.out.print("Enter New Age: ");
                        int newAge = sc.nextInt();
                        student.setAge(newAge);
                        break;

                    case 3:
                        sc.nextLine();
                        System.out.print("Enter New Course: ");
                        String newCourse = sc.nextLine();
                        student.setCourse(newCourse);
                        break;

                    default:
                        System.out.println("Invalid choice!");
                        return;
                }

                System.out.println("Student updated successfully!");
                return;
            }
        }

        System.out.println("Student not found.");
    }
}