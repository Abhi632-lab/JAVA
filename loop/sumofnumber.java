package loop;
import java.util.Scanner;
public class sumofnumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value of n : ");
        int n = sc.nextInt();
        int count = 1;
        int sum = 0;

        while(count <= n){
            sum = sum + count;
            count ++;
        }
        System.out.println(sum);
    }
}
