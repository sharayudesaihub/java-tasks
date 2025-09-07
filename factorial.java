import java.util.Scanner;

public class factorial {
    public static void main(String[] args) {
        
        System.out.println(factorialofnum());
    }

    public static int factorialofnum(){
        Scanner input = new Scanner(System.in);
        System.out.println("enter number :");
        int num=input.nextInt();
        int result=1;
        int i=1;
        while(i<=num){
          result *=i;
          i++;
        }
        
      return result;
        
        
    }
}
