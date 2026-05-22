package condition;
import java.util.Scanner;
public class squar {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of length : ");
        int l = sc.nextInt();
        System.out.print("enter the value of breath : ");
        int b = sc.nextInt();

        if (l == b){
            System.out.print("it is square ");
        } else {
            System.out.print("it is not square ");
        }
    }
}
