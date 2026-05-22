package function01;
import java.util.Scanner;

public class mult {
    public static int multp(int a, int b){
        int result = a*b;
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of a: ");
        int a = sc.nextInt();
        System.out.println("Enter the value of b: ");
        int b = sc.nextInt();
        int result = multp(a,b);
        System.out.println(result);
    }
}
