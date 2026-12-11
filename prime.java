import java.util.Scanner;
public class prime {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        
        if(n>=0&&n<=2){
            System.out.println("prime");
        }
        else if(n>2){
            String a="prime";
            for(int i=2;i<(n^(1/2));i++){
                if(n%i==0){
                    a="not prime";
                    break;
                }
                
                }
            System.out.println(a);
            }
        else{
            System.out.println("not prime");
        }
        }
        
    }
    

