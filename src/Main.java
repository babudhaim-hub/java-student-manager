import java.util.Scanner;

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

    public static Student findOldestStudent(Student[] students) {

        Student oldest = students[0];

        for (Student s : students) {
            if (s.getAge() > oldest.getAge()) {
                oldest = s;
            }
        }

        return oldest;
    }
    public static int countAdults(Student[] students){
        int adultCount = 0;

        for (Student st : students) {
            if (st.isAdult()) {
                adultCount++;
            }
        }
        return adultCount;
    }
    public static void displayStudents(Student[] students){
        System.out.println("\n===== Student List =====");
        for (Student st : students) {
            System.out.println(st);
            //st.displayInfo();
        }
    }

    public static Student[] createStudents() {

        Scanner input = new Scanner(System.in);

        System.out.print("How many students? ");
        int studentCount = input.nextInt();

        if (studentCount <= 0) {
            System.out.println("Invalid count");
            return new Student[0];
        }

        Student[] students = new Student[studentCount];

        for (int i = 0; i < studentCount; i++) {

            input.nextLine();

            System.out.print("Student " + (i + 1) + " Name: ");
            String name = input.nextLine();

            System.out.print("Student " + (i + 1) + " Age: ");
            int age = input.nextInt();

            students[i] = new Student(name, age);
        }

        return students;
    }
    public static void main(String[] args) {

        Student[] students = createStudents();

        displayStudents(students);

        System.out.println("Number of Adults: " + countAdults(students));

        Student oldest = findOldestStudent(students);

        System.out.println("\nOldest Student:");
        oldest.displayInfo();
    }


}