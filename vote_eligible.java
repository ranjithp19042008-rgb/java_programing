import java.util.Scanner;
public class vote_eligible {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a age:");
        int age=sc.nextInt();
        System.out.println("Enter a citizenship Status:");
        String citizen=sc.next();
        if(age>=18){
            System.out.println("your age is eligible");
            if("Indian".equals(citizen)){
                System.out.println("You Eligible to vote");
            }
            else{
                System.out.println("You not eligible to vote");
            }
        }
        else{
            System.out.println("Your age is not eligible");
        }
        sc.close();
    }
    
}
