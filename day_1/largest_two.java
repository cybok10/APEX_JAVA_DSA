import java.util.Scanner;

public class largest_two {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        
        System.out.println("enter number 1 : ");
        int num1=scan.nextInt();
        System.out.println("enter number 2 :");
        int num2=scan.nextInt();

        if(num1>num2){
            System.out.println("number 1 is lager number");
        }
        else{
            System.out.println("number 2 is larger number");
        }
    }
    
}
