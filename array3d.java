import java.util.Scanner;
public class array3d {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        int c=sc.nextInt();
        int w=sc.nextInt();
        int[][][] arr = new int[w][c][r];
        for(int i=0;i<w;i++){

                        System.out.println("block"+i+":");
                        for(int j=0;j<c;j++){
                            for(int k=0;k<r;k++){
                                arr[i][j][k]=sc.nextInt();
                            }
                            System.out.println();
                        }
                        
                       }
                       

        for(int i=0;i<w;i++){

                        System.out.println("block"+i+":");
                        for(int j=0;j<c;j++){
                            for(int k=0;k<r;k++){
                                System.out.print(arr[i][j][k]+" ");
                            }
                            System.out.println();
                        }
                        
                       }
    }
    
}
