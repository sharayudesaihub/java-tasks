import java.util.Scanner;

public class Input{
 public static void main(String[] args) {
     Scanner inputs =new Scanner(System.in);
     System.out.println("enter your name :");
     String name = inputs.nextLine();
     System.out.println("welcome "+ name);

     Scanner num1 = new Scanner(System.in);
     System.out.print("enter no.1:");
      int no=inputs.nextInt();

     Scanner num2 = new Scanner(System.in);
     System.out.print("enter no.2:");
      int no2=inputs.nextInt();
      
     System.out.print(" Sum is : "+( no + no2));
 }
}
// W,w