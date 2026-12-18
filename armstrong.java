public class armstrong {
    static int sub(int a, int b){
        return a-b;
}
    static void sub(int a,int b,int c){
        c=sub(a,b);
        System.out.println(c);
    }
    static double sub(double a,double  b){
        
        return a-b;
    }
    public static void main(String[]args){
      
       sub(20,10,0);
       

    }
    
}
