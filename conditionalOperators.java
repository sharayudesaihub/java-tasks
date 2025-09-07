import java.util.Scanner;

public class conditionalOperators {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Are you a Female? (true/false)");
        boolean isFemale = input.nextBoolean();
        
        System.out.println("Are you a Male? (true/false)");
        boolean isMale = input.nextBoolean();
        
        if (isFemale && !isMale) {
            System.out.println("You are a Female");
        } else if (!isFemale && isMale) {
            System.out.println("You are a Male");
        } else if (isFemale && isMale) {
            System.out.println("You can enter true for only one option");
        } else if (!isFemale &&  !isMale) {
            System.out.println("You can enter false for only one option");
        } else if (isFemale && isMale) {
            System.out.println("You can enter true for only one option");
        }
         
        
        input.close();
    }
}
