import java.util.Scanner;
public class purchase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a amount");
        int amount = sc.nextInt();
        System.out.print("Enter a membership Type:");
        String membership = sc.next();
        double discount;
        if(amount>=5000){
            if("premium".equals(membership)){
               discount = amount*0.2;
               System.out.println("your discount adjust:" + discount);
               System.out.println("Your final bill:" + (amount - discount));
            }
            else{
               discount = amount*0.1;
               System.out.println("your discount adjust:" + discount);
               System.out.println("Your final bill:" + (amount - discount));
            }
            
        }
        else if (amount>=2000 && amount<5000){
               discount = amount*0.1;
               System.out.println("your discount adjust:" + discount);
               System.out.println("Your final bill:" + (amount - discount));
        }
        else{
               discount = amount*0;
               System.out.println("your discount adjust:" + discount);
               System.out.println("Your final bill:" + (amount - discount));
        }
    }
}
