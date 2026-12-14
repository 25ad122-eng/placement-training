import java.util.Scanner;
public class D_arr {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
     System.out.print("Enter row");
     int columns=sc.nextInt();
     System.out.print("Enter column");
     int rows=sc.nextInt(); 
     int[][] mat=new int[columns][rows];  
     for(int i=0;i<columns;i++){
        System.out.println("row"+i+":");
        for(int j=0;j<rows;j++){
            System.out.print("Enter a number"+j+":");
            mat[i][j]=sc.nextInt();

        }

     }
     for(int l=0;l<columns;l++){
        System.out.print("\nrow"+l+":");
        for(int m=0;m<rows;m++){
          
            System.out.print(mat[l][m]+" ");

        }

     }
    }
    
    
}
