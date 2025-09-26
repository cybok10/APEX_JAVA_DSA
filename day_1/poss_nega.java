import java.util.Scanner;

public class poss_nega {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);

        System.out.println("enter the number : ");
        int num=scan.nextInt();

        if(num==0){
            System.out.println("zero");
        }
        else if (num>=1) {
            System.out.println("passitive");
            
        }
        else if (num<1) {
            System.out.println("negative");
        }
        else{
            System.out.println("invalid number");
        }
    }
}
