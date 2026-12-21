public class scope {
    String name;
    static void change(int a){
        a=20;//local scope
        System.out.println(a);
    }
    static void changename(scope s){
        s.name = "xyz";
    }
    public static void main(String[] args) {
        int a =25;
        System.out.println(a);
        change(a);
        System.out.println(a);
        scope s1 = new scope();
        s1.name="abc";
        System.out.println(s1.name);
        changename(s1);
        System.out.println(s1.name);
    }
}
