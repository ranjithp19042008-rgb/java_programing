class zoo{
    void action(){
        System.out.println("Animals");
    }
}
class lion extends zoo {
    @Override
    void action(){
        System.out.println("lion is running...");
    }
}
class cat extends zoo{
    @Override
    void action(){
        System.out.println("cat is sleeping..");
    }
}
class bird extends zoo{
    @Override
    void action(){
        System.out.println("Bird is flying...");
    }
}
public class hierachical {
        public static void main(String[] args) {
            lion d = new lion();
            cat c = new cat();
            bird b = new bird();
            d.action();
            c.action();
            b.action();
    }
}
