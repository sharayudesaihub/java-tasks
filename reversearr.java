public class reversearr{
    public static void main(String[] args){
        int[] arr = {1,3,5,7,4,6,8};
        int[] newarr = reverse(arr); // Call reverse and store the result
        displayarr(arr);
        System.out.print("the reverse arr : ");
        displayarr(newarr);  
       
    }
    public static int[] reverse(int[] arr){
        int[] newarr = new int[arr.length];
           int i = arr.length-1;
           int j = 0;
           while(i>=0){
            newarr[j] = arr[i];
            j++;
            i--;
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