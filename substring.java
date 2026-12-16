public class substring {
    public static void main(String[] args) {
        String s1 = " program ";
        String result = s1.substring(3);
        // its start with the 3 index value upto end of the string
        System.out.println(result);
        String result2 = s1.substring(1,4);
        //its start with the index value1 and end with the index-1
        System.out.println(result2);
        //upper case
        String up = s1.toUpperCase();
        System.out.println(up);
        //lower case
        String low = s1.toLowerCase();
        System.out.println(low);
        //trim
        String trim = s1.trim();
        System.out.println(trim);

    }
}
