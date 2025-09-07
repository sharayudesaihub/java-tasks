public class bitwiseAND {
     public static void main(String[] args){
        int a= 14;
        int b= 4;

        int result = a & b; // AND

        int result2 = a | b; // OR

        int result3 = a ^ b; //XOR

        int result4 = a << 1; // LEFT SHIFT

        int result5 = a >> 3; // RIGHT SHIFT

        int result6 = ~a; // NOT 

        System.out.println("bitwise AND operation result of  "+ a  + " , " +  b);
        System.out.println(result);

        System.out.println("bitwise OR operation result of  "+ a  + " , " +  b);
        System.out.println(result2);

        System.out.println("bitwise XOR operation result of  "+ a  + " , " +  b);
        System.out.println(result3);

        System.out.println("bitwise LEFT SHIFT operation result of  "+ a  + " , " +  b);
        System.out.println(result4);

        System.out.println("bitwise RIGHT SHIFT operation result of  "+ a  + " , " +  b);
        System.out.println(result5);

        System.out.println("bitwise RIGHT SHIFT operation result of  "+ a  );
        System.out.println(result6);
    }
    }
    
    

