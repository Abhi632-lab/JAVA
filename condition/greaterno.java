package condition;
import java.util.Scanner;
public class greaterno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of a : ");
        int a = sc.nextInt();
        System.out.print("Enter the value of b : ");
        int b = sc.nextInt();

        if(a>b){
            System.out.println("the number you entered is greater");
        } else {
            System.out.println("the number you entered is smaller");
        }
    }
}
