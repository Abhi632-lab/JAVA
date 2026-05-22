package condition;
import java.util.Scanner;
public class largest3No {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number : ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if(a >= b && a >= c){
            System.out.println("a is the largest number ");
        } else if(b > c){
            System.out.println("b is the largest number ");
        } else {
            System.out.println("c is the largest number ");
        }
    }
}
