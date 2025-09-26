import java.util.Scanner;

public class mark_average {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int sum=0;
        for (int i=1;i<=5;i++) {
            System.out.println("enter the mark "+ i + ":");
            int mark=scan.nextInt();
            sum+=mark;
        }
        float avg=sum/5;
        System.out.println("the average number is: " + avg);
        if (avg>=90) {
            System.out.println("distintion!!!");
            
        }
        else if (avg>=75 && avg<90) {
            System.out.println("first divicion");
        }
        else if (avg>=50 && avg<75) {
            System.out.println("second division");
        }
        else{
            System.out.println("fail");
        }
    }
}
