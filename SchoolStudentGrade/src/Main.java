
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        StudentGrade studentGrade = new StudentGrade();

        System.out.println("How many students do you have:");
        int totalStudent = scanner.nextInt();
        System.out.println();

        System.out.println("How many subjects do they offer:");
        int totalSubject = scanner.nextInt();
        System.out.println();

        studentGrade.setNumberOfStudentWithSubject(totalStudent, totalSubject);

         for (int counter = 0; counter < totalStudent; counter++) {

            System.out.println("Enter student name:");
            String name = scanner.next();

            studentGrade.setStudentName(counter, name);

            System.out.println("Entering Score for Student " + (counter + 1));

            for (int index = 0; index < totalSubject; index++) {

                int score;

                while (true) {
                    System.out.println("Enter score(s) for subject " + (index + 1) + ":");
                    score = scanner.nextInt();

                    if (score >= 0 && score <= 100) {
                        break;
                    }

                        System.out.println(
                                "Invalid score! Score must be between 0 and 100."
                        );
                }

                studentGrade.setGrade(counter, index, score);
            }

            System.out.println();
        }

 System.out.println("======================================================================");

        System.out.printf("%-15s", "NAME");

        for (int subject = 0; subject < totalSubject; subject++) {
            System.out.printf("%-10s", "SUB" + (subject + 1));
        }

        System.out.printf("%-10s%-10s%n", "TOTAL", "AVE");

        System.out.println("======================================================================");

          for (int student = 0; student < totalStudent; student++) {

            int total = 0;

            System.out.printf("%-15s", studentGrade.getStudentName(student));

            for (int subject = 0; subject < totalSubject; subject++) {

                int score = studentGrade.getGrade(student, subject);

                total += score;

                System.out.printf("%-10d", score);
            }

            double average = (double) total / totalSubject;

            System.out.printf("%-10d%-10.2f%n", total, average);
        }

        System.out.println("======================================================================");
    }
}
