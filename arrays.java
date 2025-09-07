public class arrays {
    public static void main(String[] args) {

        // method one of defining array

        // int[] myarr = new int[5];
        // myarr[0] = 1;
        // myarr[1] = 2;
        // myarr[2] = 3;
        // myarr[3] = 4; 
        // myarr[4] = 5;

        // System.out.println(myarr[0]);
        // System.out.println(myarr[1]);
        // System.out.println(myarr[2]);
        // System.out.println(myarr[3]);
        // System.out.println(myarr[4]);


        //method two of defining array and traversing of array

        int[] newarr = {12,24,35,45,57,68};
        int i = 0;
        while(i<newarr.length){
            System.out.println(newarr[i]);
            i++;
        }
        
    }
}
