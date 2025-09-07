import java.util.Scanner;
public class searchingarray {
    public static void main(String[] args) {
        int[] myarr = {12,11,0,6,2,9,44,67};
        Scanner input = new Scanner(System.in);
        System.out.println("enter the number you want to find");
        int num = input.nextInt();
        if (isfound(myarr, num)) {
            System.out.println("Your number is in the array.");
        } else {
            System.out.println("Your number is not in the array.");
        }
        

    }
    public static boolean isfound(int[] myarr,int num){
        int i = 0;
        while(i<myarr.length){
            if(myarr[i] == num){             
                return true;
            }
            i++;
        }
        
       return false;
    } 
}
