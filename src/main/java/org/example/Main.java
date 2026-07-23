package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static String[] students = new String[5];
    static Scanner input = new Scanner(System.in);

    static void subjects(String subject, double[] grades) {
        System.out.println("Please enter the " + subject + " Grades of the 5 students");
        for (int i = 0; i < students.length; i++) {
            System.out.println("enter the "+ subject +" grade of " + students[i] + ":");
            grades[i] = input.nextDouble();
            while (grades[i] < 0 || grades[i] > 100) {
                System.out.println("Invalid grade\n" + "Grades must be between 0 and 100");
                grades[i] = input.nextDouble();
            }
        }
    }

    static void grade(double mark){
        if (mark >= 85) {
            System.out.println("The grade A");
        } else if (mark >= 75) {
            System.out.println("The grade B");
        }else if (mark >= 65) {
            System.out.println("The grade C");
        } else if (mark >= 50) {
            System.out.println("The grade D");
        }else {
            System.out.println("The grade F");
        }
    }

    static void highestMark(double[] grades){
        double highestMark = 0;
        for (int i = 0; i < grades.length; i++) {
            if (grades[i] > highestMark) {
                highestMark = grades[i];
            }
        }
        System.out.println(highestMark);
    }

    static void averageMark(double[] grades){
        double averageMark = 0;
        double sum = 0;
        for (int i = 0; i < grades.length; i++) {
            sum += grades[i];
        }
        averageMark = sum / grades.length;
        System.out.println(averageMark);
    }

    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        double[] englishGrades = new double[5];
        double[] mathGrades = new double[5];
        double[] bioGrades = new double[5];

        System.out.println("Please enter the names of the 5 students");
        for (int i = 0; i < students.length; i++) {
            students[i] = input.nextLine();
        }
        subjects("English", englishGrades);
        subjects("Math", mathGrades);
        subjects("Biology", bioGrades);

        int menuChoice;
        do {
            System.out.println(
                    "1 Show All Students names\n" +
                    "2 Show all Students grades in each subject\n" +
                    "3 Search Student by name\n" +
                    "4 Count Passed Students\n" +
                    "5 highest grade in each subject\n" +
                    "6 avg grade in each subject\n" +
                    "0 Exit");
            menuChoice = input.nextInt();
            switch (menuChoice) {
                case 0:
                    System.out.println("Exit, THANK YOU");
                    break;

                case 1:
                    System.out.println("Students names:");
                    for (int i = 0; i < students.length; i++) {
                        System.out.println(students[i]);
                    }
                    break;

                case 2:
                    System.out.println("Student grades in English:");
                    for (int i = 0; i < englishGrades.length; i++) {
                        System.out.println("The student "+ students[i] +" got:"+englishGrades[i]);
                        grade(englishGrades[i]);
                    }
                    System.out.println("Student grades in Math:");
                    for (int i = 0; i < mathGrades.length; i++) {
                        System.out.println("The student "+ students[i] +" got:"+mathGrades[i]);
                        grade(mathGrades[i]);
                    }
                    System.out.println("Student grades in Bio");
                    for (int i = 0; i < bioGrades.length; i++) {
                        System.out.println("The student "+ students[i] +" got:"+bioGrades[i]);
                        grade(bioGrades[i]);
                    }
                    break;

                case 3:
                    boolean found = false;
                    System.out.println("Enter the name of the student to search:");
                    input.nextLine(); // This line eats the leftover '\n' from the menuChoice
                    String searchName = input.nextLine();
                    for (int i = 0; i < students.length; i++) {
                        if (searchName.equalsIgnoreCase(students[i])) {
                            System.out.println("The student grade in English: " + englishGrades[i] + "\n" +
                            "The student grade in Math: " + mathGrades[i] + "\n" +
                            "The student grade in Biology: " + bioGrades[i] );
                            found = true;
                            break;
                        }
                    }
                    if (!found) {System.out.println("student is not found");}
                    break;

                case 4:
                    int countPassedStudents = 0;
                    System.out.println("number of passed students");
                    for (int i = 0; i < students.length; i++) {
                        if (englishGrades[i]>=50 && mathGrades[i]>=50 && bioGrades[i]>=50) {
                            countPassedStudents++;
                        }
                    }
                    System.out.println("Count passed students: " + countPassedStudents);
                    break;

                case 5:
                    System.out.println("Highest grade in each subject:");
                    System.out.println("Highest grade in English");
                    highestMark(englishGrades);
                    System.out.println("Highest grade in Math");
                    highestMark(mathGrades);
                    System.out.println("Highest grade in Biology");
                    highestMark(bioGrades);
                    break;
                case 6:
                    System.out.println("Average grade in each subject:");
                    System.out.println("Average grade in English");
                    averageMark(englishGrades);
                    System.out.println("Average grade in Math");
                    averageMark(mathGrades);
                    System.out.println("Average grade in Biology");
                    averageMark(bioGrades);
                    break;

                default:
                    System.out.println("Invalid choice");
                    break;

            }
        }while (menuChoice != 0);
    }
}