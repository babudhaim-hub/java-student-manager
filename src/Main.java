import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.io.FileNotFoundException;

class Student {
    private String name;
    private int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    boolean isAdult() {
        return age >= 18;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age + "}";
    }
}

public class Main {

    public static Student findOldestStudent(ArrayList<Student> students) {

        Student oldest = students.get(0);

        for (Student s : students) {
            if (s.getAge() > oldest.getAge()) {
                oldest = s;
            }
        }

        return oldest;
    }
    public static int countAdults(ArrayList<Student> students){
        int adultCount = 0;

        for (Student st : students) {
            if (st.isAdult()) {
                adultCount++;
            }
        }
        return adultCount;
    }
    public static void displayStudents(ArrayList<Student> students){
        System.out.println("\n===== Student List =====");
        for (Student st : students) {
            System.out.println(st);
            //st.displayInfo();
        }
    }
    public static int readValidAge(Scanner input, int studentNo) {

        int age;

        while (true) {

            try {

                System.out.print("Student " + studentNo + " Age: ");
                age = input.nextInt();

                if (age < 0) {
                    System.out.println("Age cannot be negative");
                    continue;
                }
                input.nextLine();
                return age;

            } catch (Exception e) {

                System.out.println("Invalid number");
                input.nextLine();

            }
        }
    }
    public static int readValidStudentCount(Scanner input) {

        int studentCount;

        while (true) {

            try {

                System.out.print("How many students? ");
                studentCount = input.nextInt();

                if (studentCount < 0) {
                    System.out.println("Student count cannot be negative");
                    continue;
                }

                return studentCount;

            } catch (Exception e) {

                System.out.println("Invalid number");
                input.nextLine();
            }
        }
    }
    public static String readValidName(Scanner input, int studentNo){
        String name;

        while (true) {

            System.out.print("Student " + studentNo + " Name: ");
            name = input.nextLine();

            if (name.trim().isEmpty()) {
                System.out.println("Name cannot be empty");
            } else {
                return name;
            }
        }
    }
    public static ArrayList<Student> createStudents() {

        Scanner input = new Scanner(System.in);

        int studentCount = readValidStudentCount(input);
        input.nextLine();

        //Student[] students = new Student[studentCount];
        ArrayList<Student> students = new ArrayList<>();

        for (int i = 0; i < studentCount; i++) {

            String name = readValidName(input, i+1);
            int age = readValidAge(input, i+1);

            students.add(new Student(name, age));
        }

        return students;
    }

    public static void saveStudentsToFile(ArrayList<Student> students) {

        try {

            FileWriter writer = new FileWriter("students.txt");

            for (Student s : students) {

                writer.write(s.getName() + "," + s.getAge() + "\n");
            }

            writer.close();

            System.out.println("Students saved successfully.");

        } catch (IOException e) {

            System.out.println("Error saving students.");
        }
    }

    public static void readStudentsFromFile() {

        try {

            File file = new File("students.txt");

            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {

                String line = reader.nextLine();

                System.out.println(line);
            }

            reader.close();

        } catch (FileNotFoundException e) {

            System.out.println("File not found.");
        }
    }
    public static void main(String[] args) {

        ArrayList<Student> students = createStudents();

        if (students.isEmpty()) {
            System.out.println("No students to display.");
            return;
        }

        displayStudents(students);

        System.out.println("Number of Adults: " + countAdults(students));

        Student oldest = findOldestStudent(students);

        System.out.println("\nOldest Student:");
        oldest.displayInfo();

        saveStudentsToFile(students);

        readStudentsFromFile();
    }


}