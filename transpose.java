import java.util.Scanner;
public class transpose {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a row:");
        int r = sc.nextInt();
        System.out.print("Enter a column:");
        int c = sc.nextInt();
        int[][] m = new int[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                m[i][j] = sc.nextInt();
            }
        }
        System.out.println("Transpose matrix");
        for(int i=0;i<c;i++){
            for(int j=0;j<r;j++){
                System.out.print(m[j][i] + " ");
            }
            System.out.println();
        }
    }
}
