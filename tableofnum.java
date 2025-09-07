import java.util.Scanner;
public class tableofnum {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
         System.out.println("enter number:");
         int number = input.nextInt();
          System.out.println("table of:" + number);
       tableOf(number);

    }
    
    // using for loop
    // public static int tableOf(){
    //     Scanner input = new Scanner(System.in);
    //     System.out.println("enter number:");
    //     int number = input.nextInt();
    //     int result = 0;
    //     int i=0;
    //    for(i=0;i<10;i++){
    //        result+=number;
    //         System.out.println(result);
    //    }
    //    return result;
    // }
    public static void tableOf(int number){
        int i=0;
        while(i<=10){
            System.out.println(number + "*" + i + "=" + (number*i));
            i++;
        }
    }
    
}
