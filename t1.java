package test;
import java.util.Scanner;

public class t1 {


    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        if(a>0){
            System.out.println(a+" is positive  number");
        }
        else if(a<0){
            System.out.println(a+" is negative number");
        }
        else{
            System.out.println(a+" is zero");
        }
        sc.close();
        


    }
    
}
