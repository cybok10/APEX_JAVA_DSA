import java.util.Scanner;

public class vote_eligible {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);

        System.out.println("enter you age: ");
        int age=scan.nextInt();

        if (age==0) {
            System.out.println("invalid age enter valid age!!!");
        }
        else if (age>=18) {
            System.out.println("you are eligible for vote!!!");
        }
        else{
            System.out.println("ohhhh!!!! ...you are not eligible for vote!!!");
        }
    }
}
