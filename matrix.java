import java.util.Scanner;
public class matrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Rows:");
        int rows = sc.nextInt();
        System.out.print("Enter columns:");
        int columns = sc.nextInt();
        int[][] a = new int[rows][columns];
        int[][] b = new int[rows][columns];
        int[][] c = new int[rows][columns];
        int[][] d = new int[rows][columns];
        System.out.println("Enter First Matrix");
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                a[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter Second Matrix:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                b[i][j] = sc.nextInt();
            }
        }
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                c[i][j] = a[i][j]+b[i][j];
            }
        }
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                d[i][j] = a[i][j]-b[i][j];
            }
        }
        System.out.println("Addition:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                System.out.print(c[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Subtraction:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                System.out.print(d[i][j] + " ");
            }
            System.out.println();
        }
    }   
}
