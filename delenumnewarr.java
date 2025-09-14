import java.util.Scanner;
public class delenumnewarr {
    public static void main(String[] args) {
        int[] arr ={2,4,6,9,6,4,2,3,1};
        Scanner input = new Scanner(System.in);
        System.out.println("enter the number you want to delete from array :");
        int num = input.nextInt();
        // occurens(arr,num);
        // newlist(arr,num);
        displayarr(newlist(arr, num));
        
        
    }

    public static int occurens(int[] arr,int num){
        int i = 0;
        int size = 0;
        while(i<arr.length){
            if(arr[i] == num){
                size +=1;
            }
            i++;
        }
         return size;
    }

    public static int[] newlist(int[] arr,int num){
        int newSize = arr.length - occurens(arr, num);
        int[] newarr = new int[newSize];
        int i = 0;
        int j = 0;
        while(i<arr.length){
            if(arr[i]!=num){
                newarr[j] = arr[i];
                j++;
            }
            i++;
        }
        return newarr;
        
    }
     
    public static void displayarr(int[] newarr){
     int j = 0;
        while(j<newarr.length){
          System.out.print(newarr[j] +" ");
              j++;
        }
        System.out.println();
    }
}
