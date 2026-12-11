import java.util.Scanner;
public class armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number:");
        int n = sc.nextInt();
        int original = n;
        int temp =n;
        int sum=0;
        int count =0;
        if(n<0){
            System.out.println("Not an Armstrong Number");
        }else{
            do { 
                count++;
                temp = temp/10;
            } while (temp!=0);
            temp=n;
            while(temp!=0){
                int digit = temp%10;
                sum=sum+(int) Math.pow(digit,count);
                temp=temp/10;
            }
            if(original==sum){
                System.out.println(original + " is a Armstrong Number");
            }
            else{
                System.out.println(original + " is  not a Armstrong Number");
            }
            sc.close();
        }
        
    }
}
