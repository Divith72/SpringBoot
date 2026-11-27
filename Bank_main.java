abstract class Payment{
    int id ;
    abstract public boolean validate(); 
}

class Gpay extends Payment{
    public  boolean validate(){
        return false;
    }
}

class Phone_pay extends Payment{
    public  boolean validate(){
        return false;
    }
}


class Paytm extends Payment{
    public  boolean validate(){
        return false;
    }
}


public class Bank_main {
    public static void  main(String[] args ){
        Payment p = new Gpay();
        
    }
}
