package Firstpackage;

import java.util.Scanner;

public class Student extends User {
    private String department;

    public Student(String username, int password, String department) {
        super(username, password);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public void showmenu() {
        Scanner sc = new Scanner(System.in);
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("1.take assessment");
            System.out.println("2.logout");

            System.out.print("Enter your option:");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    takeassessment();
                    break;
                case 2:
                    loggedIn = false;
                    break;
                default:
                    System.out.println("Wrong choice");
            }
        }
    }

    public void takeassessment() {
        System.out.println("completed your assessment");
    }
}