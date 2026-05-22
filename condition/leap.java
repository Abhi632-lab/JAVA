package condition;
import java.util.Scanner;
public class leap {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the year : ");
        int n = sc.nextInt();

        if(n % 4 == 0){
            System.out.print("the year you entered is leap year");
        } else {
            System.out.print("not leap year");
        }
    }
}
