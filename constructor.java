class constructor {
    String name;
    int age;
    constructor() {
        name = "ABC";
        age = 30;
    }
    void display(){
        System.out.println(name);
        System.out.println(age);
    }   
    public static void main(String[] args){
        constructor c = new constructor();
        c.display();
    }
}
