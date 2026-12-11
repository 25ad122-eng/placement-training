import java.util.Scanner;
public class diamond {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int k=1;k<=2*i-1;k++){
                System.out.print("*");
            } System.out.println();}
        for(int l=n-1;l>=1;l--){
            for(int x=1;x<=n-l;x++){
                System.out.print(" ");
            }
            for(int y=1;y<=2*l-1;y++){
                System.out.print("*");
            }
                
            System.out.println();
    }}
}
