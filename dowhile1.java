import java.util.Scanner;
public class dowhile1 {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     int choice;
     do { 
         System.out.println(" menu ");
         System.out.println("1.home");
         System.out.println("2.menu");
         System.out.println("3.menu");
         choice=sc.nextInt();
     } while (choice!=0);  
     System.out.println("program exit"); 
    }
    
}
