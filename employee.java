import java.util.Scanner;
class emp {
    String name;
    int rollno;
    double marks;
    void displayname(){
        System.out.println("Student name"+name);
        System.out.println("Student roll"+rollno);
        System.out.println("Student marks"+marks);
    }
}
public class employee{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        emp em=new emp();
        em.name=sc.nextLine();
        em.rollno=sc.nextInt();
        em.marks=sc.nextInt();
        em.displayname();
        sc.close();
        
    }

}