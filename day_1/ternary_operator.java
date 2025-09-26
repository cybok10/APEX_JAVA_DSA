import java.util.Scanner;
public class ternary_operator {
    public static void main(String[] args) {
       /* int a=10;
        int b=20;

        String max=(a>b) ? "a is max" : "b is max";
        System.out.println("max value: "+max);  */

        Scanner scan=new Scanner(System.in);

        System.out.println("enter your age: ");
        int age=scan.nextInt();

        String eligible=((age!=0)&&(age>=18)) ? "you are eligible" : "you are not eligible";

        System.out.println(eligible);
    }
}
