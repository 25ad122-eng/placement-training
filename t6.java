package test;
import java.util.Scanner;

public class t6 {
    public static void main(String[]args){
    Scanner st= new Scanner(System.in);
    int a=st.nextInt();
    if(a%400==0 ||( a%4==0 && a%100!=0)){
        System.out.println("This is leap year");

    } 
    else{
        System.out.println("This is not leap year");
    }
    st.close();

    
}}
