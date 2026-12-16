import java.util.Scanner;
public class second {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter rows");
        int rows=sc.nextInt();
        System.out.println("Enter the column");
        int col=sc.nextInt();
        int[][]arr=new int[rows][col];
        for(int i=0;i<col;i++){
            for(int j=0;j<rows;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        int max=arr[0][0];
        int max2=arr[0][0];
        for(int l=0;l<col;l++){
            for(int m=0;m<rows;m++){
                if(arr[l][m]>max){
                    max2=max;
                    max=arr[l][m];
                    
                }
                else if(arr[l][m]>max2){
                    
                    max2=arr[l][m];
                    
                }
                }
            } System.out.println(max2);
        }
   
    }
    

