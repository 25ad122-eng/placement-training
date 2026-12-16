public class string4 {
    public static void main(String[] args) {
    String s=new String("Hello world"); 
    char[] c=s.toCharArray();
    int left=0;
    int right=c.length - 1;
    while(left<right){
        char temp=c[left];
        c[left]=c[right];
        c[right]=temp;
        left++;
        right--;

    } 
    System.out.println(c);  
    }
    
}
