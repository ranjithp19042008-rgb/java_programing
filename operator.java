public class operator {
    public static void main(String[] args) {
        // arithmetic operator
        int a = 30;
        int b=10;
        System.out.println("Addition = " +  (a+b));
        System.out.println("subraction = " + (a-b));
        System.out.println("Multiplication = " + (a*b));
        System.out.println("Division = " + (a/b));
        System.out.println("Modulos = " + (a%b));
        //relational operator
        int m1=10;
        int m2=20;
        System.out.println("greater : " + (m1>m2));
        System.out.println("lesser : " + (m1<m2));
        System.out.println("equal : " + (m1==m2));
        System.out.println("greater than or equal : " + (m1>=m2));
        System.out.println("lesser than or equal : " + (m1<=m2));
        System.out.println("not equal : " + (m1!=m2));
        // logical operator
        int attendance = 80;
        boolean feepaid = true;
        System.out.println(attendance >= 75 && feepaid);
        boolean hasID = false;
        boolean haspass = true;
        System.out.println(hasID || haspass);
        boolean isAbsent = false;
        System.out.println(!isAbsent);
        //Assignment operator
        int A = 10;
        System.out.println(A+=5);
        System.out.println(A-=3);
        System.out.println(A*=2);
        System.out.println(A/=4);
        System.out.println(A%=3);
        //Unary operator
        int B = 10;
        System.out.println(+B);
        System.out.println(-B);
        boolean ispass=false;
        System.out.println(!ispass);
        //increment and decrement
        int x=10;
        int y=++x;
        System.out.println(x);
        System.out.println(y);
        y=x++;
        System.out.println(x);
        System.out.println(y);
       
    }
    
}
