
import java.util.Scanner;
public class calculator {
    static int add( int a ,int b){
        return a+b;
    }
    static int sub( int a ,int b){
        return a-b;
    }
    static int mul( int a ,int b){
        return a*b;
    }
    static int div( int a ,int b){
        return a/b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.print("Enter a choice(+,-,*,/):");
        String choice = sc.next();
        if("+".equals(choice)){
            int c=add(a,b);
            System.out.println(c);
        }
        else if("-".equals(choice)){
            int c=sub(a,b);
            System.out.println(c);
        }
        else if("*".equals(choice)){
            int c=mul(a,b);
            System.out.println(c);
        }
        else if("/".equals(choice)){
            int c=div(a,b);
            System.out.println(c);
        }

        else{
            System.out.println("invalid choice");
        }

    }
}
