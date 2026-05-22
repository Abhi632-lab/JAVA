package condition;
import java.util.Scanner;
public class grade {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the percentage : ");
        int p = sc.nextInt();

        if(p > 90){
            System.out.print("Excellent");
        } else if (p > 80) {
            System.out.print("Very good");
        } else if (p > 70 ) {
            System.out.print("Good");
        } else if (p > 60) {
            System.out.print("can do better");
        } else if (p > 50 ) {
            System.out.print("avreage");
        } else if (p > 40) {
            System.out.print("below avg");
        } else {
            System.out.print("fail");
        }
    }
}
