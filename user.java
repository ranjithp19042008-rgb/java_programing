import java.util.Scanner;
public class user {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a blocks:");
        int blocks=sc.nextInt();
        System.out.print("Enter Rows:");
        int rows = sc.nextInt();
        System.out.print("Enter columns:");
        int columns = sc.nextInt();
        int[][][] arr = new int[blocks][rows][columns];
        for(int i=0;i<blocks;i++){
            for(int j=0;j<rows;j++){
                for(int k=0;k<columns;k++){
                    arr[i][j][k] = sc.nextInt(); 
                }
                System.out.println();
            }
            System.out.println("Next Block");
        }
        System.out.println("3D_Array");
        for(int i=0;i<blocks;i++){
            for(int j=0;j<rows;j++){
                for(int k=0;k<columns;k++){
                    System.out.print(arr[i][j][k] + " ");
                }
                System.out.println();
            }
            System.out.println("Next Block");
        }
        sc.close();
    }
}


