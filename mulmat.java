import java.util.Scanner;
public class mulmat {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n1=sc.nextInt();
        int n2=sc.nextInt();
        int[][] arr=new int[n1][n2];
        System.out.println("block 1");
        for(int i=0;i<n1;i++){
            for(int j=0;j<n2;j++){
                arr[i][j]=sc.nextInt();

            }
            System.out.println();

        }
        for(int x=0;x<n1;x++){
            for(int y=0;y<n2;y++){
                System.out.print(arr[x][y]+" ");

            }
            System.out.println();

        }
        System.out.println("\n");

        for(int l=0;l<n1;l++){
            for(int m=0;m<n2;m++){
                System.out.print(arr[m][l]+" ");

            }
            System.out.println();

        }
    }

    
}
