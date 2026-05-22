package condition;
import java.util.Scanner;
public class positiveornegative {
//    private static Object s;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value : ");
        int a = sc.nextInt();

//        if(a < 0){
//            System.out.println("negative");
//        } else {
//            System.out.println("positive");
//        }
        String s = a<0?"negative":"positive";
        System.out.println(s);
    }
}
