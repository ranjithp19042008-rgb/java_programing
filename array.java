public class array {
    public static void main(String[] args) {
        int[] num1 = {10,20,30};
        System.out.println("Method 1:");
        for(int i=0;i<num1.length;i++){
            System.out.println(num1[i]);
        }
        int[] num2 = new int[3];
        num2[0]=40;
        num2[1]=50;
        num2[2]=60;
        System.out.println("Method 2:");
        for(int i=0;i<num2.length;i++){
            System.out.println(num2[i]);
        }


    }
}
