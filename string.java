
public class string {
    public static void main(String[] args) {
        String s1 = "java";
        String s2 = "python";
        System.out.println(s1==s2);
        System.out.println(s1.length());
        System.out.println(s1.charAt(0));
        for(int i=0;i<s1.length();i++){
            System.out.println(s1.charAt(i));
        }

        System.out.println(s1.equals(s2));
        int n1=10;
        String n2="22";
        System.out.println(n1+n2);
        System.out.println(s1 + s2);


    }
}
