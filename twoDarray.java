public class twoDarray {
    public static void main(String[] args) {
        // int[][] myarr=new int[3][3];

        // myarr[0][0]=1;
        // myarr[0][1]=2;
       
        // System.out.println(myarr[0][1]);

        // traversing of 2d array

        int[][] newarr={{1,2,3},{4,5,6},{7,8,9}};
        int i = 0;
        while(i<newarr.length){
            int j = 0;
            while(j<newarr[i].length){
            System.out.print(newarr[i][j] +" ");
                j++;
            }
            System.out.println();
            i++;
        }
    }
}
