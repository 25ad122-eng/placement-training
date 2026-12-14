import java.util.Scanner;
public class h {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n1=sc.nextInt();
        int n2=sc.nextInt();
        int[][] a=new int[n1][n1];
        int[][] b=new int[n2][n2];
        int[][] c=new int[n1][n2];
        System.out.println("matrix1");
        for(int i=0;i<n1;i++){
            for(int j=0;j<n1;j++){
                a[i][j]=sc.nextInt();
            }
            System.out.println();
        }
        System.out.println("matrix1");
        for(int k=0;k<n2;k++){
            for(int l=0;l<n2;l++){
                b[k][l]=sc.nextInt();
            }
            System.out.println();
        }
        for(int m=0;m<n1;m++){
            for(int n=0;n<n2;n++){
                c[m][n]=a[m][n]+b[m][n];
            }
        }
        for(int p=0;p<n1;p++){
            for(int q=0;q<n2;q++){
                System.out.print(c[p][q]+" ");
            }
            System.out.println();
        }
        
     
    }
    
}
