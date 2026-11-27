import java.util.Scanner;



abstract class Validate {
    abstract boolean login(int id , String password);
}


class Faculty extends Validate{
    public boolean login(int id , String password){
        return false;
    }
}


class Student extends Validate{
    public boolean login(int id ,String password){
        return false; 
    }

}


public class System_main {
    public static void main(String[] args){
        
        Scanner sc = new  Scanner(System.in);
        
        Faculty f = new Faculty();
        Student s = new Student();
        int i=0;
        System.out.print("WELCOME");

        while (i<3) {
            int option = sc.nextInt();
            
            switch(option){
                case 1:
                
                  break;
        
                default:
                  break;
            }
        }

        sc.close();
    }
}
