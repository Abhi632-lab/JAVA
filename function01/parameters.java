package function01;
// syntax of parameters.
import java.util.Scanner;

public class parameters {
   public static void calculatesum(int num1, int num2) { // this is parameters or formal parameters.
       // (its comes under function definition)
       int sum = num1 + num2;
        System.out.print("sum is : " + sum);
        return;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of a : ");
        int a = sc.nextInt();

        System.out.println("Enter the value of b : ");
        int b = sc.nextInt();

        calculatesum(a,b);// this is argument or actual parameters.(it's comes under function call)
    }
}
