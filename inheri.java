class animal{
    void eat(){
        System.out.println("Animal is eating");
    }
}
class dog extends animal{
    void bark(){
        System.out.println("Dog is Barking");
    }
}
public class inheri {
    public static void main(String[] args) {
        dog d = new dog();
        d.eat();
        d.bark();
    }
    
}
