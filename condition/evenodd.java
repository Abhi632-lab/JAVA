package condition;
import java.util.Scanner;
public class evenodd {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n : ");
        int n = sc.nextInt();

        if(n % 2 == 0){
            System.out.print("the number you Enter is Even ");
        }

        else
    {
            System.out.print("the number you enter is odd");
        }
    }
}
