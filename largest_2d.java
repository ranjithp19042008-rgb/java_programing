import java.util.Scanner;
public class largest_2d {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a Row:");
        int r = s.nextInt();
        System.out.print("Enter a Columns:");
        int c = s.nextInt();
        int[][] arr = new int[r][c];
        System.out.println("Enter a array elements:");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                arr[i][j] = s.nextInt();
            }
        }
        int max = arr[0][0];
        int max2 = 0;
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(max<arr[i][j]){
                    max2 = max;
                    max = arr[i][j];
                }
            }
        }
        System.out.println("First largest: " + max);
        System.out.println("Second largest: " + max2);
    }
}
