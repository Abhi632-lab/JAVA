package condition;
import java.util.Scanner;
public class rectangle {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the value of length : ");
        int l = sc.nextInt();
        System.out.print("enter the value of breath : ");
        int b = sc.nextInt();

        int area = l*b;
        System.out.println("area of rectangle : " +area);

        int perimeter = 2*(l+b);
        System.out.println("primeter of rectangle : " +perimeter);

        if(area > perimeter){
            System.out.print("area is greater than perimeter");
        } else {
            System.out.print("area is less than perimeter");
        }
    }
}
