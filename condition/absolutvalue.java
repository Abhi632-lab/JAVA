package condition;
import java.util.Scanner;
public class absolutvalue {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the value : ");
        int n = sc.nextInt();

        if(n<0){
            n = n * (-1);
        }
        System.out.print("the absolut value is : " +n);
    }
}
