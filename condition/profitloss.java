package condition;
import java.util.Scanner;
public class profitloss {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the selling price : ");
        int sp = sc.nextInt();
        System.out.print("Enter the cost price : ");
        int cp = sc.nextInt();

        if (sp > cp){
            System.out.println("seller making profit");
            System.out.print("profit : "+(sp - cp));
        } else {
            System.out.print("Seller making loss");
            System.out.print("loss : "+(cp - sp));
        }
    }
}
