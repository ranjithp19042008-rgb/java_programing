import java.util.Scanner;
public class ifcondition {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a mark:");
        int mark = sc.nextInt();
        //if codition & if-else codition 
        if(mark>35){
            System.out.println("PASS");
            //nested-if condition
            if(mark>=75){
                System.out.println("DISTINCTION");
            }
            else{
                System.out.println("NOT A DISTINCTION");
            }
        }
        //else-if statement
        else if(mark==35){
            System.out.println("just pass");
        }
        else{
            System.out.println("FAIL");
        }
        sc.close();

    }
    
}
