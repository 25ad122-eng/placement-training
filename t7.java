package test;
import java.util.Scanner;
public class t7 {
    public static void main(String[] args) {
     Scanner sc= new Scanner(System.in);
     String t=sc.nextLine();
     long a=sc.nextInt();
     if(a>=5000){
        if(t.equals("Premium")){
        long s = a*10/100;
        System.out.println("the amount is"+(a-s));
        }
        else{
            long s = a*20/100;
            System.out.println("the amount is"+(a-s));

        }
    }
    else{
        if(a>=2000){
            long s = a*20/100;
            System.out.println("the amount is"+(a-s));

        }
        else{
            
            System.out.println("the amount is"+a);
        }
    }   
    }
    
}
