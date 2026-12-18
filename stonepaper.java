import java.util.Random;
import java.util.Scanner;

class game {
    String a;
    boolean check(String[] b){
        boolean t=false;
        for(String s:b){
            if(a.equals(s)){
                t=true;
                break;
            }
        }return t;

    }
    void win(String c){
        if(a.equals("stone")&&c.equals("paper")){
            System.out.println("out");
        }
        else if(a.equals("paper")&&c.equals("Scissors") ){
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

    
}
public class stonepaper{
    public static void main(String[] args) {
        int o=0;
        while(true){
            o++;
            System.out.println("match"+o+":");
        Scanner sc=new Scanner(System.in);
        Random r=new Random();
        System.out.print("you: ");
        game g=new game();
        g.a=sc.nextLine();
        String[] b={"stone","paper","Scissors"};
        boolean t=g.check(b);

        
        if(t==true){
        String c=b[r.nextInt(b.length-1)]; 
        System.out.println("com: "+c);
        g.win(c);
        
        
    }
    else{
        System.out.println("invalid");
    }

    
        System.out.println();}

        }        
}