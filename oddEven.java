import java.util.Scanner;
public class oddEven {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the number here:");
        int num = input.nextInt();
        
        if ( num == 0 || num % 2 == 0 ){
           System.out.println("number is Even.");
        }else {
            System.out.println("number is Odd.");
        }
    }
}
