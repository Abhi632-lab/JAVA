package exam;
import java.util.Scanner;
public class conditionalstatement {
    public static void main(String[] args) {
//        boolean isSunUp = false;
//        if(isSunUp == true)
//            System.out.println("day");
//        else
//            System.out.println("night");
//
//        int age = 18;
//        if(age >= 18){
//            System.out.println("can vote");
//        }else{
//            System.out.println("can,t vote");
//        }
//    }// if - else
        Scanner sc = new Scanner(System.in);
        //pen = 10; notebook = 40

//        int cash = sc.nextInt();
//        if (cash < 10) {
//            System.out.println("cannot buy anything");
//            System.out.println("get more cash");
//        }
//
//        else if(cash > 10 && cash < 40){
//            System.out.println("can get 1 thing");
//        }
//        else {
//            System.out.println("can get both");
//        }
        //conditional statement - SWITCH
        int day = 1;
        switch (day){
            case 1 :
                System.out.println("Monday");
                break;
            case 2 :
                System.out.println("tuesday");
                break;
            default :
                System.out.println("wed - sun");
        }
    }
}
