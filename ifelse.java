import java.util.Scanner;

public class ifelse 
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.err.println("enter your age");
        int age= input.nextInt();
        if(age < 18)
        {
            System.out.println(" you'r not adult");
        }else
        {
            if (age>= 18)
            {
                System.out.println("you'r adult");
            }else
            {
              System.err.println("enter valid age");
            }
        }

    }
    
}
