package test;
import java.util.Scanner;

public class t10 {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
     int m=sc.nextInt();
     int i=1;
     int j=0;
     while(i<=10){
        j=i*m;
        System.out.println(i+" x "+m+" = "+j);
        i++;


     }   
    }
    
}
