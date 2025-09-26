import java.util.Scanner;

public class find_weekend {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("1. monday 2.tuesday 3.wednesday 4.thursday 5.friday 6.saturday 7.sunday");
        int day=scan.nextInt();

        switch (day) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("this is weekdays!!!!");
                break;
            case 6:
            case 7:
                System.out.println("this is weekend!!!");
                break;
            default:
                System.out.println("invalid");
                break;
        }
    }
}
