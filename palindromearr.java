public class palindromearr {
    public static void main(String[] args) {
        int[] arr = {1,3,5,7,5,3,1};
        if(ispalindrome(arr) == true){
           System.out.println("array is pallindrome");
        }else{
            System.out.println("array is not pallindrome");
        }
    }

    public static boolean ispalindrome(int[] arr){

        int i = 0;
        int j = arr.length-1;
       
        while(i<j){
           
              if(arr[i]!=arr[j]){
                return false;
              }
            j--;
            i++;
        }
        return true;
    }
}
