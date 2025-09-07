import java.util.Scanner;
public class returntype {
    public static void main(String[]args){
        int first = readnum();
        int second = readnum();
        int sum = first+second;
        System.out.println("the sum of your numbers is :" + sum);
    }

    public static int readnum(){      //return type int which is return num given by user
        Scanner input = new Scanner(System.in);
        System.out.println("enter number :");
        int num = input.nextInt();
        return num;
    }
}
