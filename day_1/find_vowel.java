import java.util.Scanner;

public class find_vowel {
    public static void main(String[] args) {
        
        Scanner scan=new Scanner(System.in);
        System.out.println("enter the char : ");
        char alpha=scan.next().charAt(0);
       alpha = Character.toLowerCase(alpha);

        switch(alpha){
            case 'a':
                
            case 'e':
               
            case 'i':
                
            case 'o':
                
            case 'u':
                System.out.println("vowel");
                break;
            default:
                System.out.println("consutent");
        }


    }
}
