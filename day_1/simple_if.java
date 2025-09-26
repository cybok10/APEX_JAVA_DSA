import java.util.Scanner;
public class simple_if {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);

        System.out.println("enter you age : ");
        int age=scan.nextInt();
        if (age<=0) {
            System.out.println("invalid ");
        }
        else if (age==1) {
            System.out.println("children");
            
        }
        else if (age >=12 && age <=20) {
            System.out.println("tweenty");
            
        }
        else if (age >=21 && age <=25) {
            System.out.println("young-tweenty");
            
        }
        else if (age >=26 && age <=29) {
            System.out.println("late-tweenty");
            
        }
        else if (age >=30 && age <=35) {
            System.out.println("young-thirty");
            
        }
        else if (age >=36 && age <=39) {
            System.out.println("late-thirty");
            
        }
        else if (age >40) {
            System.out.println("middle age");
            
        }
        
        
    }
}
