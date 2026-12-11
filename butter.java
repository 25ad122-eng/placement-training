import java.util.Scanner;
public class butter {
    public static void main (String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<=n;i++){
            
        for(int k=0;k<i;k++){
            System.out.print("*");
        }
        for(int j=1;j<=(n-i)*2;j++){
            System.out.print(" ");
        }
        for(int p=0;p<i;p++){
            System.out.print("*");
        }
        System.out.println();
        }
        for(int l=n-1;l>=1;l--){
            
        for(int m=0;m<l;m++){
            System.out.print("*");
        }
        for(int q=1;q<=(n-l)*2;q++){
            System.out.print(" ");
        }
        for(int o=0;o<l;o++){
            System.out.print("*");
        }
        System.out.println();
    }
    
}}
