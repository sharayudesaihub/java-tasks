public class TypeConversion {
    public static void main(String[] args) {
        System.out.println("implicit type conversion");
        float num= 5;
        System.out.println(num);

        // float is bigger than int(5) so he can covert 5 into float (5.0) this happend only if type is bigger than input type.

        System.out.println("explicit type coversion");
        int number=(int) 5.0f;
        System.out.println(number);
        // int is lesser than float but e forcefully conver float(5.0) into int(5) by using (int) 5.0f.
    }
}
