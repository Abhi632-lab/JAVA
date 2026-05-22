package condition;
import java.util.Scanner;
public class calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum;
        System.out.println("Enter the value of a : ");
        int a = sc.nextInt();
        System.out.println("Enter  thw value of b : ");
        int b = sc.nextInt();
        System.out.print("Enter the operator : ");
        char ch = sc.next().charAt(0);

        switch (ch){
            case  '+' :
                 sum = a+b;
                System.out.println("Addition : " +sum);
                break;
            case '-' :
                 sum = a - b;
                System.out.println("substation : " +sum);
                break;
            case '*' :
                sum = a*b;
                System.out.println("multipication : " +sum) ;
                break;
            case '/' :
                sum = a/b;
                System.out.println("division : " +sum);
                break;
            default:
                System.out.println("thanku");
        }
    }
}
