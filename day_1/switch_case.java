import java.util.Scanner;

public class switch_case {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
         
        System.out.println("enter the month: ");
        int mark=scan.nextInt();

        switch (mark/10) {
            case 1:
                System.out.println("fail");
                break;
            case 2:
                System.out.println("D grade");
                break;
            case 3:
                System.out.println("C grade");
                break;
            case 4:
                System.out.println("C+ grade");
                break;
            case 5:
                System.out.println("B grade");
                break;
            case 6:
                System.out.println("B+ grade");
                break;
            case 7:
                System.out.println("A grade");
                break;
            case 8:
                System.out.println("A+ grade");
                break;
            case 9:
                System.out.println("o grade");
                break;
            default:
                System.out.println("fail");
                break;
        }
    }
}
