public class operatortask {
    public static void main(String[] args) {
        
    
    int a =10;
    int b =5;
    // System.out.println("no 1:> 10");
    // System.out.println("no 2:> 5");
    // System.out.println("a+b : " + (a+b));
    // System.out.println("a-b : "+ (a-b));
    // System.out.println("a*b : " + a*b);
    // System.out.println("a/b : " + a/b);
    // System.out.println("a%b : " + a%b);


    float c= 2;
    float d= 3;
    // System.out.println("a*b : " + c*d);

    // System.out.println("Perimeter of Rectangle : " +(a + b + c + d) );
 
    // System.out.println("Area of traingle : "+ (1/2)*a*b);


    int P=20000;
    double T=10.5;
    double R=1.4;
    System.out.println("Simple Interest = "+ ((P*(T*R))/100));

    double pint= P * Math.pow((1+R/100), T);
    System.out.println("compaund Interest = "+ pint);
    }

    
}
