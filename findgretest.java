import java.util.Scanner;
public class findgretest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter first number");
        int num1 = input.nextInt();
        System.out.println("enter second number");
        int num2 = input.nextInt();
        System.out.println("enter third number");
        int num3 = input.nextInt();
        int numb = 0 ;

        if(num1 > num2 && num1 > num3){
            System.out.println("first number is greter than second and third");
        } else if( num2 > num1 && num2 > num3){
             System.out.println("Second number is greter than first and third");
        }else if(num3 > num2 && num3 > num1){
             System.out.println("third number is greter than second and first");
        }
    }
}
