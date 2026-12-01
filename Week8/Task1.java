import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        try {
            FileWriter writer = new FileWriter("student_data.csv");
            writer.write("Name,Roll Number,Total Marks,Obtained Marks,Percentage,Grade,Status\n");

            for (int i = 1; i <= n; i++) {
                System.out.println("\nStudent " + i);

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Roll Number: ");
                String rollNumber = sc.nextLine();

                System.out.print("Enter Total Marks: ");
                double totalMarks = sc.nextDouble();

                System.out.print("Enter Obtained Marks: ");
                double obtainedMarks = sc.nextDouble();
                sc.nextLine();

                double percentage = (obtainedMarks / totalMarks) * 100;

                char grade;
                if (percentage >= 85) {
                    grade = 'A';
                } else if (percentage >= 70) {
                    grade = 'B';
                } else if (percentage >= 50) {
                    grade = 'C';
                } else if (percentage >= 40) {
                    grade = 'D';
                } else {
                    grade = 'F';
                }

                String status;
                if (grade == 'F') {
                    status = "Fail";
                } else {
                    status = "Pass";
                }

                writer.write(name + "," + rollNumber + "," + totalMarks + "," + obtainedMarks + "," + percentage + "%," + grade + "," + status + "\n");
            }
            writer.close();

            System.out.println("\n'student_data.csv' created successfully!!");

        } catch (IOException e) {
            System.out.println("Error occurred: " + e.getMessage());
        }
        sc.close();
    }
}