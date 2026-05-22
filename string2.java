import java.util.Scanner;
public class string2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your first name: ");
        String firstname = sc.nextLine();

        System.out.println("Enter your last name: ");
        String lastname = sc.nextLine();

        System.out.println("your full Name is "+firstname+" "+lastname);
        System.out.println(firstname + lastname);
    }
}
