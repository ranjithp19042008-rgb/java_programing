import java.util.Scanner;
public class matrixmultiple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a rows and colmuns  for first matrix:");
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();
        System.out.println("Enter a rows and columns for second matrix:");
        int r2 = sc.nextInt();
        int c2 = sc.nextInt();
        if(c1!=r2){
            System.out.println(" multiplication is not possible");
        }else{
            int[][] m1 = new int[r1][c1];
            int[][] m2 = new int[r2][c2];
            int[][] mul = new int[r1][c2];
            System.out.println("Enter a First matrix:");
            for(int i=0;i<r1;i++){
                for(int j=0;j<c1;j++){
                    m1[i][j] = sc.nextInt();
                }
            }
            System.out.println("Enter a Second Matrix:");
            for(int i=0;i<r2;i++){
                for(int j=0;j<c2;j++){
                    m2[i][j] = sc.nextInt();
                }
            }
            for(int i=0;i<r1;i++){
                for(int j=0;j<c2;j++){
                    mul[i][j] = 0;
                    for(int k=0;k<c1;k++){
                        mul[i][j]+=m1[i][k]*m2[k][j];
                    }
                }
            }
            for(int i=0;i<r1;i++){
            for(int j=0;j<c2;j++){
                System.out.print(mul[i][j] + " ");
            }
            System.out.println();
        }
        }
    }
    
}
