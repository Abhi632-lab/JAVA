package function01;
import java.util.Scanner;
public class overloading {
    public static int sum(int a, int b){
        return a+b;
    }
    public static int sum(int a, int b, int c){
        return a+b+c;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int sum = sum(5,6,4);
        System.out.println(sum);
    }
}
