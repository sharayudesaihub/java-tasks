import java.util.Scanner;

public class LCM {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter first number : ");
        int num1 = input.nextInt();
        System.out.print("enter second number : ");
        int num2 = input.nextInt();
      System.out.println(lcm(num1 ,num2));  
    }

    public static int lcm(int num1,int num2){
        

        int result=0;
        int i = 1;
        while(i<num2){
            result= num1* i;
            if (result % num2 == 0){
             return result;

            }
            i++;
        }
        
       return 0;
    }
}
