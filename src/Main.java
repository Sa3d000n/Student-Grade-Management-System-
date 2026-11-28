
import java.util.Scanner;

public class Main {

    public static int readGrade(Scanner scan, String studentName, String subject) {
        System.out.println("Please enter the " + subject + " grade of " + studentName + ":");
        int grade = scan.nextInt();
        while (!isValidGrade(grade)) {
            System.out.println("Invalid grade.");
            System.out.println("Please enter the " + subject + " grade of " + studentName + ":");
            grade = scan.nextInt();
        }
        return grade;
    }

    public static boolean isValidGrade(int grade) {
        return grade >= 0 && grade <= 100;
    }

    public static void enterStudents(String[] studentNames, int[][] grades, String[] subjects, Scanner scan) {
        for (int i = 0; i < studentNames.length; i++) {
            System.out.println("Please enter the name of student " + (i + 1) + ":");
            studentNames[i] = scan.next();
            for (int j = 0; j < subjects.length; j++) {
                grades[i][j] = readGrade(scan, studentNames[i], subjects[j]);
            }
        }
    }

    public static double getAverage(int[] studentGrades) {
        int total = 0;
        for (int j = 0; j < studentGrades.length; j++) {
            total += studentGrades[j];
        }
        return total / (double) studentGrades.length;
    }

    public static boolean isPassed(int[] studentGrades, int passMark) {
        return getAverage(studentGrades) >= passMark;
    }

    public static int findStudent(String[] studentNames, String name) {
        for (int i = 0; i < studentNames.length; i++) {
            if (studentNames[i].equalsIgnoreCase(name)) {
                return i;
            }
        }
        return -1;
    }

    public static void displayStudentGrades(String studentName, int[] studentGrades, String[] subjects) {
        System.out.print(studentName + ": ");
        for (int j = 0; j < studentGrades.length; j++) {
            System.out.print(subjects[j] + " = " + studentGrades[j] + "  ");
        }
        System.out.println();
    }

    public static void displayStudentNames(String[] studentNames) {
        System.out.println("Displaying all students names...");
        for (int i = 0; i < studentNames.length; i++) {
            System.out.println(studentNames[i]);
        }
        System.out.println();
    }

    public static void displayGrades(String[] studentNames, int[][] grades, String[] subjects) {
        System.out.println("Displaying all students grades...");
        for (int i = 0; i < studentNames.length; i++) {
            displayStudentGrades(studentNames[i], grades[i], subjects);
        }
        System.out.println();
    }

    public static void searchStudent(String[] studentNames, int[][] grades, String[] subjects, int passMark, Scanner scan) {
        System.out.println("Please enter the name of the student you want to search for:");
        String name = scan.next();
        int index = findStudent(studentNames, name);
        if (index == -1) {
            System.out.println("Student not found.");
        } else {
            System.out.println("Student found.");
            displayStudentGrades(studentNames[index], grades[index], subjects);
            System.out.println("Average: " + getAverage(grades[index]));
            if (isPassed(grades[index], passMark)) {
                System.out.println("Status: Passed");
            } else {
                System.out.println("Status: Failed");
            }
        }
        System.out.println();
    }

    public static int countPassedStudents(int[][] grades, int passMark) {
        int passed = 0;
        for (int i = 0; i < grades.length; i++) {
            if (isPassed(grades[i], passMark)) {
                passed++;
            }
        }
        return passed;
    }

    public static void displayMenu() {
        System.out.println("Choose one of these choices");
        System.out.println("1. Show All Students names.\n"
                + "2. Show all Students grades in each subject.\n"
                + "3. Search Student by name.\n"
                + "4. Count Passed Students\n"
                + "0. Exit");
    }

    public static void main(String[] args) {
        int studentsCount = 5;
        int subjectsCount = 3;
        int passMark = 50;
        String[] studentNames = new String[studentsCount];
        int[][] grades = new int[studentsCount][subjectsCount];
        String[] subjects = {"Math", "Science", "English"};
        boolean showMenu = true;
        Scanner scan = new Scanner(System.in);
        enterStudents(studentNames, grades, subjects, scan);
        do {

            displayMenu();
            int choice = scan.nextInt();
            switch (choice) {
                case 1:
                    displayStudentNames(studentNames);
                    break;

                case 2:
                    displayGrades(studentNames, grades, subjects);
                    break;

                case 3: {
                    searchStudent(studentNames, grades, subjects, passMark, scan);
                    break;
                }

                case 4: {
                    int passed = countPassedStudents(grades, passMark);
                    System.out.println("Passed Students: " + passed + "\n");
                    break;
                }

                case 0:
                    System.out.println("Exiting the Student Grade Management System. Goodbye!");
                    showMenu = false;
                    break;

                default:
                    System.out.println("Invalid choice! Please select a valid option (0-4).");
                    break;
            }
        } while (showMenu);

    }
}
