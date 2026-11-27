interface Parent_A{
    void m1();
}
interface Parent_B{
    void m1();
}

class Child implements Parent_A,Parent_B{
    public void m1(){
        System.out.print("Hello");
    } 

}
public class Interface_main{
    public static void main(String[] args){
        Child c = new Child();
        c.m1();
    }
}