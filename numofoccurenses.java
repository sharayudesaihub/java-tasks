import java.util.Scanner;
public class numofoccurenses{
    public static void main(String [] args){
        int[] arr ={1,3,9,1,6,9,3,8,1};
        Scanner input = new Scanner(System.in);
        System.out.println("enter the number you want to find");
        int num = input.nextInt();

        int count = 0;
        int i = 0;
        while(i< arr.length){
            if(arr[i]==num){
               count++;
            }
            i++;                
        }
        
        if(count >0){
             System.out.println("your number is found in array "  +  count  +  " times");
        }else if(count<=0){
             System.out.println("your number is not found in array ");
        }
         

    }
}