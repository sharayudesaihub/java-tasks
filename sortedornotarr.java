import java.util.Scanner;
public class sortedornotarr {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter the length of numbers :");
        int lenth = input.nextInt();
        int[] arr = new int[lenth];
        int i = 0;
        while(i<arr.length){
            System.out.print("enter the "+ i + " th number :");
            arr[i] = input.nextInt();
           
            i++;
        } 
       if( isSorted(arr)){
        System.out.println("array is assendingly sorted");
       }else{
        System.out.println("array is not sorted");
       };

       if( isSorteds(arr)){
        System.out.println("array is dessendingly sorted");
       }else{
        System.out.println("array is not sorted");
       };
        
    }

    public static boolean isSorted(int[] arr){
        int i = 1;
        while(i<arr.length){
            if(arr[i] < arr[i-1]){
                return false;
            }
            i++;
        }
        return true;
    }
    public static boolean isSorteds(int[] arr){
        int i = 1;
        while(i<arr.length){
            if(arr[i] < arr[i-1]){
                return false;
            }
            i++;
        }
        return true;
    }
         
}
