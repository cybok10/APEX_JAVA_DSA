import java.util.Scanner;

public class leap_year {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("enter the year: ");
        int year=scan.nextInt();

        if (year==0) {
            System.out.println("invalid");
        }
        else if (year%4==0) {
            System.out.println("leap year");
        }
        else{
            System.out.println("not a leap year");
        }
    }
}
