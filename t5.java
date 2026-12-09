package test;

import java.util.Scanner;

public class t5 { 
    public static void main (String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number");
        System.out.print("N1: ");
        int N1=sc.nextInt();
        System.out.print("N2: ");
        int N2=sc.nextInt();
        System.out.print("N3: ");
        int N3=sc.nextInt();
        if(N1>N2){
            if(N1>N3){
                System.out.println(N1+" is large");

            }
            else{
                System.out.println(N3+" is large");
            }
        }
        else{
            if(N2>N3){
                System.out.println(N2+" is large");
            }
            else{
                System.out.println(N3+" is large");
            }
        }
        sc.close();
    }
    
}
