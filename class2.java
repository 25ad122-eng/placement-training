public class class2 {
    static void change(int x){
        x=20;
        System.out.println("Inside Method"+x);
    }
    public static void main(String[] args) {
    class2 ww= new class2();
     int a=10;
     System.out.println("Before method:"+a);
     ww.change(a);
     System.out.println("After method:"+a); 
    }
    
}
