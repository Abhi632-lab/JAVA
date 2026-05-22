package exam;
import java.util.Arrays;
public class casting {
    public static void main(String[] args){
        // casting
        double price = 100.00;
        double finalPrice = price + 18;

        System.out.println(finalPrice);

        int p = 100;
        int fp = p + (int)18.0; // implictic casting : loss of data
        System.out.println(fp);

        //constants
        int age = 30;
        age = 31;
        age = 32;

       final float PI = 3.14F; // final is use to fixe the value

    }
}
