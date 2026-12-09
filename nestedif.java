import java.util.Scanner;
public class nestedif {
    public static void main (String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your ages");
        System.out.print("Age 1: ");
        int age1=sc.nextInt();
        System.out.print("Age 2: ");
        int age2=sc.nextInt();
        System.out.print("Age 3: ");
        int age3=sc.nextInt();
        if(age1>age2){
            if(age1>age3){
                System.out.println(age1+" is the oldest");

            }
            else{
                System.out.println(age3+" is the oldest");
            }
        }
        else{
            if(age2>age3){
                System.out.println(age2+" is the oldest");
            }
            else{
                System.out.println(age3+" is the oldest");
            }
        }
        sc.close();
    }
    
}
