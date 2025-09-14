public class sumofarray {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7};

        int i = 0;
        int result = 0;
        while(i < arr.length){            
            result += arr[i]; 
            i++;
           
        }
         System.out.println("sum of array is :" + result);
        int avg = result/ arr.length;
         System.out.println("aveger of array is : " + avg);
        
    }
}
