import java.util.Scanner;
public class pos_or_neg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number:");
        int num = sc.nextInt();
        if(num>=0)
            {
            System.out.println("number is positiver");
        }
        else{
            System.out.println("number is negative");
        }
    }
    
}
