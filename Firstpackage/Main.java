package Firstpackage;

import java.util.Scanner;

public class Main {
    public static void main() {
        User fac=new Faculty("faculty",12345);
        User stud=new Student("student",54321,"EEE");

        System.out.println("welcome to exam portal");
        System.out.println("1.student login");
        System.out.println("2.faculty login");
        System.out.println("3.exit()");

        Scanner sc = new Scanner(System.in);
        int choice=sc.nextInt();

        switch(choice){
            case 1:
                studentlogin(stud);
                break;
            case 2:
                facultyLogin(fac);
                break;
            case 3:
                System.out.println("thank you");
                System.exit(0);
            default:
                System.out.println("Invalid choice");
        }

        sc.close();
    }

    private static void studentlogin(User stud) {
        System.out.println("you are in student login page");
        System.out.println("enter your username");

        Scanner sc = new Scanner(System.in);
        String usname=sc.nextLine();

        System.out.println("enter your password");
        int password=sc.nextInt();

        if(stud.authenticate(usname,password)){
            stud.showmenu();
        }else{
            System.out.println("invalid username or password");
        }

        sc.close();
    }


    public static void facultyLogin(User fac) {
    
        System.out.println("you are in faculty login page");
        System.out.println("enter your username");
    
        Scanner sc = new Scanner(System.in);
        String usname=sc.nextLine();

        System.out.println("enter your password");
        int password=sc.nextInt();

        if(fac.authenticate(usname,password)){
            fac.showmenu();
        }else{
            System.out.println("invalid username or password");
        }

        sc.close();
    }
}
