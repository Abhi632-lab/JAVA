package loop;
import java.util.Scanner;
public class nNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the value of n : ");
        int n = sc.nextInt();
        int count = 1;

        while(count <= n){
            System.out.println(count);
            count++;
        }
    }
}
