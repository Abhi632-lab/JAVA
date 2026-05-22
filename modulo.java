import java.sql.SQLOutput;
import java.util.Scanner;
public class modulo{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the value of a : ");
        int a = sc.nextInt();
        System.out.print("enter the value of b : ");
        int b = sc.nextInt();
        int r = a%b;
        System.out.println("the remender when "+a+" is divided is "+b+" is " +r);
    }
}