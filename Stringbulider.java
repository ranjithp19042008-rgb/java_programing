public class Stringbulider {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello");
        sb.append("world");
        System.out.println(sb);
        sb.insert(2,"xx");
        System.out.println(sb);
        sb.delete(3,7);
        System.out.println(sb);
        sb.deleteCharAt(2);
        System.out.println(sb);
        sb.replace(6,10,"java");
        System.out.println(sb);
        sb.reverse();
        System.out.println(sb);
        System.out.println(sb.length());
        System.out.println(sb.charAt(2));
        System.out.println(sb.capacity());
        sb.setCharAt(1,'a');
        System.out.println(sb);
    }
}
