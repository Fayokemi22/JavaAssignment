//import java.util.Scanner;
//import java.util.ArrayList;
//public class StudentGradeMethod {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        String studentName="";
//        int studentScore=0;
//        int totalScore=0;
//        String studentGrade= "";
//        double averageScore=0;
//        StudentGrade studentGradeMethod = new StudentGrade();
//             System.out.println("Enter Student Name :");
//            studentName = scanner.nextLine();
//            studentGradeMethod.setStudentName(studentName);
//
//
//            System.out.println("Enter Student Score");
//            studentScore = scanner.nextInt();
//            studentGradeMethod.setScore(studentScore);
//
//
//            System.out.println("Enter Student Total Score");
//            totalScore = scanner.nextInt();
//            studentGradeMethod.setTotalScore(totalScore);
//
//
//            System.out.println("Enter Average Score :");
//            averageScore = scanner.nextDouble();
//            studentGradeMethod.setAverage(averageScore);
//
//
//            System.out.println("Enter Student Grade");
//            studentGrade = scanner.next();
//            studentGradeMethod.setGrade(studentGrade);
//            scanner.nextLine();
//
//            System.out.println("Add more Student:");
//            String addStudent = scanner.nextLine();
//            if (studentGradeMethod.isStudent(addStudent) == false) {
//                break;
//            }
//        }
//            System.out.println("The Student name is:"+studentName);
//            System.out.println("The Student score : "+studentScore);
//            System.out.println("Student Total Score is:"+totalScore);
//            System.out.println("Student Average Score are:"+averageScore);
//            System.out.println("Student Grade are:" +studentGrade);
//        }
//}
