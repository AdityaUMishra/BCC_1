import java.util.Scanner;

public class SimpleStudentMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("\n--- Student " + i + " ---");

            System.out.print("Roll No: ");
            int rollNo = sc.nextInt();

            System.out.print("Name: ");
            String name = sc.next(); 

            System.out.print("Marks (out of 100): ");
            int marks = sc.nextInt();

            String grade;
            if (marks >= 90) grade = "A+";
            else if (marks >= 80) grade = "A";
            else if (marks >= 70) grade = "B+";
            else if (marks >= 60) grade = "B";
            else if (marks >= 50) grade = "C";
            else if (marks >= 40) grade = "D";
            else grade = "F";

            System.out.println("Result -> Roll No: " + rollNo + " | Name: " + name + " | Marks: " + marks + " | Grade: " + grade);
        }

        sc.close();
    }
}