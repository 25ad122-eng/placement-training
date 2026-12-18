import java.util.Random;
import java.util.Scanner;
public class rand {
    public static void main(String[] args) {
        int o=0;
        boolean t=false;
        while(true){
            o++;
            System.out.println("match"+o+":");
        Scanner sc=new Scanner(System.in);
        Random r=new Random();
        System.out.print("you: ");
        String a=sc.nextLine();
        String[] b={"stone","paper","Scissors"};
        for(String s:b){
            if(a.equals(s)){
                t=true;
                break;
            }}
        if(t==true){
        String c=b[r.nextInt(b.length-1)]; 
        System.out.println("com: "+c);
        
        if(a.equals("stone")&&c.equals("paper")){
            System.out.println("out");
        }
        else if(a.equals("paper")&&c.equals("Scissors")){
            System.out.println("out");
        }
        else if(a.equals("Scissors")&&c.equals("stone")){
            System.out.println("out");
        }
        else if(a.equals("stone")&&c.equals("paper")){
            System.out.println("out");
        }
        else if(a.equals(c)){
            System.out.println("draw");
        }
        else{
            System.out.println("win");
        }
    }
    else{
        System.out.println("invalid");
    }

    
        System.out.println();}

        }        
    
    

}