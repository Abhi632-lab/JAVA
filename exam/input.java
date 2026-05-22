package exam;
import java.util.Scanner;
public class input {
    public static void main(String[] args) {
        // how to take input in java ?
        Scanner sc = new Scanner(System.in);
        System.out.println("Input your age: ");
        int age = sc.nextInt();
        float agew = sc.nextFloat();
        String name = sc.next();
        // When you want to input a whole line.
        String names = sc.nextLine();
    }
}
