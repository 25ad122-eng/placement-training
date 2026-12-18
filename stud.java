public class stud {
    static void display(int a){
        if(a==0){
            return;

        }
        System.out.println(a);
        display(a-1);

    }
    public static void main(String[] args) {
     display(5);   
    }
    
}
