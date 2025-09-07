import java.util.Scanner;
public class grade {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("enter your Age here:");
        int marks = input.nextInt();

        if( marks<28){
            System.out.println("beta aap ghar jake cyle chalao!");
        } else if(marks>=28 && marks<=48){
            System.out.println("your pass! and your grade is D");
        }else if(marks>=48 && marks<=68){
            System.out.println("your pass! and your grade is C");
        }else if(marks>=68 && marks<=88){
            System.out.println("your pass! and your grade is B");
        }else if(marks>=88 && marks<=100){
            System.out.println("your pass! and your grade is A");
        }
    }
}
