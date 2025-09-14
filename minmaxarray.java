public class minmaxarray {
    public static void main(String[] args) {
        int[] arr = {23,34,67,5,3,22,46,78,54};
          System.out.println("max num is " + max(arr));
          System.out.println("min num is " + min(arr));
    }

        public static int max(int[] arr){

        int i = 0;
        int max = 0;
        while(i < arr.length){
            int j = 0;
            while(j<arr.length){
                if(arr[j]>arr[i]){
                 max = arr[j];
                }
                j++;
            }
            i++;
        }
       
          return max;
    }

    public static int min(int[] arr){
        int min = max(arr);
        int a = 0;
        while(a< arr.length){
            if(arr[a]< min){
                min = arr[a];
            }
             a++;
        }
            return min;
    }
    
}
