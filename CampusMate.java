package campusmate;

import java.util.Scanner;

public class CampusMate {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("     WELCOME TO CAMPUSMATE");
        System.out.println("================================");

        System.out.println("1. College Timetable");
        System.out.println("2. Assignment Manager");
        System.out.println("3. Study Planner");
        System.out.println("4. Study Notes");
        System.out.println("5. Exit");

        System.out.print("\nEnter your choice: ");

        int choice = sc.nextInt();

        switch (choice) {
        
            case 1:
                System.out.println("COLLEGE TIMETABLE");
                System.out.println("Monday: Java, DBMS");
                System.out.println("Tuesday: Maths, DS");
                System.out.println("Wednesday: Java, DS");
                System.out.println("Thursday: DBMS, Maths");
                System.out.println("Friday: Java, English");
                break;
            case 2:
                System.out.println("ASSIGNMENT MANAGER");
                System.out.println("1. Java Assignment");
                System.out.println("2. DBMS Assignment");
                System.out.println("3. Data Structures Assignment");
                break;
 
            case 3:
                System.out.println("STUDY PLANNER");
                System.out.println("1. Prepare for Java");
                System.out.println("2. Prepare for DBMS");
                System.out.println("3. Prepare for Data Structures");
                System.out.println("Study well and achieve your goals!");
                break;
            case 4:
                System.out.println("STUDY NOTES");
                System.out.println("1. Java Notes");
                System.out.println("2. DBMS Notes");
                System.out.println("3. Data Structures Notes");
                System.out.println("Keep learning every day!");
                break;

            case 5:
                System.out.println("Thank you for using CampusMate!");
                break;

            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }
}