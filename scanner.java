import java.util.Scanner;
public class scanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a name:");
        String name = sc.nextLine();
        System.out.println("Enter a age:");
        int age = sc.nextInt();
        System.out.println("Enter a mark:");
        float mark = sc.nextFloat();
        System.out.println("Student is present:");
        boolean present = sc.nextBoolean();
        System.out.println(name);
        System.out.println(age);
        System.out.println(mark);
        System.out.println(present);
        sc.close();    
    }    
}
