package test;
import java.util.Scanner;
public class t4 {
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        System.out.print("age:");
        int a=sc.nextInt();
        String b=sc.nextLine();
        System.out.print("citizenship:");
        String c=sc.nextLine();
        if(a>=18){
            if(c=="India"){
                System.out.println("You are eligible for vote");
            }
            else{
                System.out.println("Not eligible");
            }
        }
        else{
             System.out.println("Not eligible");
        }
        sc.close();

    }
    
}
