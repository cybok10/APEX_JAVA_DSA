import java.util.Scanner;
public class addition {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);

        System.out.println("enter the num 1 :");
        int num_1=scan.nextInt();
        System.out.println("enter the num 2 :");
        int num_2=scan.nextInt();

        int sum=num_1+num_2;
        System.out.println("the sum value : " +sum);

        //int num=5;
        //int num+=3;
        //System.out.println(num);


        int num= num_1&num_2;
        System.out.println(num);
    
    }
    
}
