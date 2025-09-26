import java.util.Scanner;

public class simple_calce {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);

        System.out.println("enter a num1 :");
        int num1=scan.nextInt();
        System.out.println("enter a num2 :");
        int num2=scan.nextInt();

        System.out.println("select which operation would you like to perform!!!.... 1.add 2.sub 3.mul 4.div 5.mod");
        int op=scan.nextInt();

        switch (op) {
            case 1:
                System.out.println("addition: "  + num1+num2);
                break;
            case 2:
                int sub=num1-num2;
                System.out.println("subration: "+ sub);
                break;
            case 3:
                System.out.println("multiplication: "+ num1*num2);
                break;
            case 4:
                System.out.println("division: "+ num1/num2);
                break;
            case 5:
                System.out.println("modulos : "+ num1%num2);
                break;
            default:
                System.out.println("enter a valid number");
                break;
        }
    }
}
