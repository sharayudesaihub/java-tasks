public class patternwhile {
    public static void main(String[] args) {
         Pattern();
         Pattern2();
        Pattern3();
         
        
    }

    public static void Pattern(){

        int rows = 0;
        while( rows < 5){
            // System.out.println("first");
            System.out.print("1*");

            int i = 0;
            while(i< rows){
                //  System.out.println("last");
                System.out.print(" 2*");
               
                i++;
            }
          System.out.println();
          rows++;
        }
        
    }


    public static void Pattern2(){
        int a = 5;
        while(a>0){
            System.out.print("*");

            int b =5;
            while(b>a){
                System.out.print(" *");
                b--;
            }
            System.out.println();
            a--;
        }

    }

    public static void Pattern3(){
        int rows = 0;
        while( rows < 6){
            System.out.print("1*");

            int i = 5;
            while(i> rows){
                System.out.print(" 2*");               
                i--;
            }
          System.out.println();
          rows++;
        }
    }

   
}
