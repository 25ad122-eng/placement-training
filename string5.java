import java.util.Scanner;
public class string5 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        String ac=sc.nextLine();
        String ss=sc.nextLine();
        String s2=sc.next();
        StringBuilder sb= new StringBuilder(ac+" ");
        System.out.println(sb.append(ss+" "));
        System.out.println(sb.insert(sb.length(),s2));



        
    }
    
}
