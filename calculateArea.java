import java.util.Scanner;
public class calculateArea {
    static int square(int a){
        return a*a;
    }
    static int rectangle(int a,int b){
        return a*b;
    }
    static double  circle(int a){
        return (double)3.14*(a*a);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a choice:(square/rectangle/circle):");
        String choice = sc.next();
        if("square".equals(choice)){
            System.out.print("Enter a sides of square:");
            int a = sc.nextInt();
            System.out.println("Area of square: "+square(a));
        }
        else if("rectangle".equals(choice)){
            System.out.print("Enter a length:");
            int a = sc.nextInt();
            System.out.print("Enter a breadth:");
            int b = sc.nextInt();
            System.out.println("Area of rectangle: "+rectangle(a, b));
        }
        else if("circle".equals(choice)){
            System.out.print("Enter a Radius:");
            int a = sc.nextInt();
            System.out.println("Area of circle: "+circle(a));
        }
        else{
            System.out.println("Invalid choice");
        }
    }
    
}
