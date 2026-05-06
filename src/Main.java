import java.util.Scanner;

class Student {
    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    boolean isAdult() {
        return age >= 18;
    }
}

public class Main {

    public static Student findOldestStudent(Student[] students) {

        Student oldest = students[0];

        for (Student s : students) {
            if (s.age > oldest.age) {
                oldest = s;
            }
        }

        return oldest;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("How many Students? ");
        int studentCount = input.nextInt();

        if (studentCount <= 0) {
            System.out.println("Invalid count");
            return;
        }

        Student[] students = new Student[studentCount];
        int adultCount = 0;

        for (int i = 0; i < studentCount; i++) {

            input.nextLine(); // FIX buffer issue

            System.out.print("Student " + (i + 1) + " Name: ");
            String name = input.nextLine();

            System.out.print("Student " + (i + 1) + " Age: ");
            int age = input.nextInt();

            students[i] = new Student(name, age);

            if (students[i].isAdult()) {
                adultCount++;
            }
        }

        System.out.println("\n===== Student List =====");
        for (Student st : students) {
            st.displayInfo();
        }

        System.out.println("Number of Adults: " + adultCount);

        Student oldest = findOldestStudent(students);

        System.out.println("\nOldest Student:");
        oldest.displayInfo();
    }


}