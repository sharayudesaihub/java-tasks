import java.util.Scanner;
public class task2 {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("Enter the number here:");
        int num=input.nextInt();

        if(num < 0){
            System.out.println("number is negetive");
        }else if(num == 0){
             System.out.println("number is not negetive not positive");
        }else if(num > 0){
            System.out.println("number is positive");
        }
        
    }
}
