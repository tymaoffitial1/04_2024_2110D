import java.util.Scanner;

public class StudentInfo {
    public static void main(String [] args) {

        Scanner input = new Scanner (System.in);

        // Collect student information
        System.out.print("Enter Full Name: ");
        String fullName = input.nextLine();

        System.out.print("Enter Index Number: ");
        String indexNumber = input.nextLine();

        System.out.print("Enter Age: ");
        int age = input.nextInt();

        System.out.print("Enter Gender (M/F): ");
        char gender = input.next().charAt(0);

        input.nextLine(); // Clear buffer

        System.out.print("Enter Department: ");
        String department = input.nextLine();

        System.out.print("Enter Level: ");
        int level = input.nextInt();

        System.out.print("Enter GPA: ");
        double gpa = input.nextDouble();

        // Determine adult status
        String adultStatus;
        if (age >= 18) {
            adultStatus = "YES";
        } else {
            adultStatus = "NO";
        }

        // Determine academic classification
        String academicClass;

        if (gpa >= 3.5 && gpa <= 4.0) {
            academicClass = "First Class";
        } else if (gpa >= 3.0) {
            academicClass = "Second Class Upper";
        } else if (gpa >= 2.5) {
            academicClass = "Second Class Lower";
        } else {
            academicClass = "Pass";
        }

        // Display student profile
        System.out.println("\n===== STUDENT PROFILE =====");
        System.out.println("Name: " + fullName);
        System.out.println("Index: " + indexNumber);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Department: " + department);
        System.out.println("Level: " + level);
        System.out.printf("GPA: %.2f%n", gpa);

        System.out.println("\nAdult Status: " + adultStatus);
        System.out.println("Academic Class: " + academicClass);
        System.out.println("===========================");

        input.close();
    }
}
