package condition;
import java.util.Scanner;
public class fever {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the temp : ");
        int temp = sc.nextInt();

        if(temp > 100){
            System.out.println("you have a fever");
        } else {
            System.out.println("you don't have a fever");
        }
    }
}
