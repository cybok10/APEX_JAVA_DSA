import java.util.Scanner;

public class month_days {
    public static void main(String[] args) {
       Scanner scan=new Scanner(System.in);
       System.out.println("enter month number: ");
       int month=scan.nextInt();
       scan.close();
       switch (month) {
        case 1:
            System.out.println("jan -31");
            break;
        case 2:
            System.out.println("feb-28");
            break;
        case 3:
            System.out.println("march-  31");
            break;
        case 4:
            System.out.println("april -30");
            break;
        case 5:
            System.out.println("may -31");
            break;
        case 6:System.out.println("jun -30");break;
        case 7:System.out.println("july -31");break;
        case 8:System.out.println("aug -31");break;
        case 9:System.out.println("sep -30");break;
        case 10:System.out.println("oct-31");break;
        case 11:System.out.println("nov-30");break;
        case 12:System.out.println("dec-31");break;
       
        default:
            System.out.println("invalid number");
            break;
       }
    }
}
