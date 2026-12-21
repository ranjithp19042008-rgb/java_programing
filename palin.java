import java.util.Scanner;
public class palin{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String rev="";
        boolean result =false;
        for(int i=s.length()-1;i>=0;i--){
            rev=rev+s.charAt(i);
        }
        if(s.equals(rev)){
            result = true;
        }
        System.out.println(result);
    }
} 
    
