import java.util.Scanner;
public class sumofoddnum {
    public static void main(String[]args){
       System.out.println("the sum of odd number till   :");
        oddNoSum();
    }


    public static int oddNoSum(){
        Scanner input = new Scanner(System.in);
        System.out.print("enter number: ");
        int num = input.nextInt();
        
        int result = 0;
        int i=0;
         
        while(i<=num){
        
            if(i % 2 !=0){
              result+=i;
 
            }
            i++;
        }
        System.out.println(result);
        return result;

    } 
   

}
