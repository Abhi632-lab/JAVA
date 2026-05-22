package condition;
import java.util.Scanner;
public class marks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the marks : ");
        int marks = sc.nextInt();

        if (marks > 33){
            System.out.println("student is pass ");
        } else {
            System.out.println("student is fail");
        }
    }
}
