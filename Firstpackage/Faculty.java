package Firstpackage;

import java.util.Scanner;

public class Faculty extends User{
    public Faculty(String username,int password){
        super(username,password);
    }
    @Override
    void showmenu() {
        
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("1.create assessment");
            System.out.println("2.logout");

            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    createassessment();
                    break;
                case 2:
                    Main.main();
                    break;
                default:
                    System.out.println("Wrong choice");
            }
            
        }while(true);

        
    }
    public void createassessment(){
        System.out.println("you are created assessment");
    }
}