package loop;
import java.util.*;

public class sqult {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int x = sc.nextInt();

       for(int i = 1; i <= x; i++){
           if(i*i == x){
               System.out.println(i);
               break;
           }
       }
    }
}
