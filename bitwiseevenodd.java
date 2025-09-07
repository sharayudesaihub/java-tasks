import java.util.Scanner;

public class bitwiseevenodd {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in); 
       System.out.println("enter number you have to check:");
       int num = input.nextInt();
       int result = num & 1; 

       if(result == 0){
           System.out.println("number is even.");
       }else if(result == 1){
        System.out.println("number is odd.");
       }else{
        System.out.println("enter valid number.");
       }
    }
}
