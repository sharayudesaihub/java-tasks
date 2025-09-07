import java.util.Scanner;

public class HCM {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter first number : ");
        int num1 = input.nextInt();
        System.out.print("enter second number : ");
        int num2 = input.nextInt();
     System.out.println(hcm(num1 ,num2)); 

        // hcm(12,18);
    }

    public static int hcm(int num1,int num2){
     int factor = 1;
     int i = 1;
     while(i<num2){
        // factor= num1 * i;
        if(num1 %i==0 && num2 %i==0){
            factor *= i;
            return factor;
        }
        i++;
     }
     return 0;
    }
}
