package condition;
import java.util.Scanner;
public class incometax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the income : ");
        int income = sc.nextInt();
        int tax;
        if (income < 500000) {
            tax = 0;
            System.out.print("tax = " +tax);
        } else if (income >= 500000 && income <= 1000000){
            tax = (int) (income * 0.20);
            System.out.print("tax = " +tax);
        } else{
            tax = (int) (income * 0.30);
            System.out.println("tax = " +tax);

        }
    }
}
