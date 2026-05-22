package condition;
import java.util.Scanner;
public class tarnay {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the marks of Student : ");
        int marks = sc.nextInt();

        String Rebook = marks >= 33 ? "pass" : "fail";
        System.out.println(Rebook);

    }
}
