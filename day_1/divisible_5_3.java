import java.util.Scanner;

public class divisible_5_3 {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("enter the number: ");
        int num=scan.nextInt();

        if (num%5==0 && num%3==0) {
            System.out.println("the divisible number is : " +num);
            
        }
        else{
            System.out.println("not divisble");
        }
        }
}
