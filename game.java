import java.util.Random;
import java.util.Scanner;
public class game {
    static int getcomputerchoice() {
        Random r = new Random();
        int choice = r.nextInt(4)+1;
        return choice;
    }
    static void displaychoice(){
        System.out.println("Welcome to game");
        System.out.println("Your choice are given below");
        System.out.println("1.stoen");
        System.out.println("2.paper");
        System.out.println("3.pencil");
        System.out.println("4.scissor");
        System.out.println("The game is start");    
    }
    static void startgame(int a,int b){
        if(a==b){
            System.out.println("draw");
        }
        else if((a==2&&b==1)||(a==3&&b==2)||(a==3&&b==4)||(a==1&&b==4) ){
            System.out.println("you win");

        }
        else{
            
            System.out.println("computer win");
        }

    }
    public static void main(String[] args) {
         displaychoice();
         Scanner sc = new Scanner(System.in);
         for (int i = 0; i < 4; i++) {
            System.out.print("enter a choice:");
            int choice2 = sc.nextInt();
            int computer = getcomputerchoice();
            System.out.println("computer choice:"+computer);
            startgame(choice2,computer);
         }
         
        
    }
}
