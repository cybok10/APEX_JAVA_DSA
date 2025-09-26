import java.util.Scanner;

public class odd_even {
    public static void main(String[] args) {
            Scanner scan = new Scanner(System.in);
            System.out.println("enter the number : ");
            int num = scan.nextInt();

            if(num==0){
                System.out.println("zero!! invalid number");
            }
            else if (num%2==0) {
                System.out.println("even number");
            }
            else if (num%2==1) {
                System.out.println("odd");
            }
            else{
                System.out.println("invalid number");
            }
    }
}
