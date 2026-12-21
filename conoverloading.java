class conoverloading {
    String name;
    int age;
    String dept;
    conoverloading() {
        name = "unkoun";
        age = 20;
        dept = "unknoun";
    }
    conoverloading(String n){
        name = n;
        age = 20;
        dept = "Not assign";
    }
    conoverloading(String name,int age){
        this.name = name;
        this.age = age;
        dept = "ece";
    }
    conoverloading(String n,int a,String d){
        name = n;
        age = 20;
        dept = d;

    }
    void display(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(dept);
    }
    public static void main(String[] args) {
        conoverloading p = new conoverloading();
        conoverloading p1 = new conoverloading("ABC");
        conoverloading p2 = new conoverloading("ABC",30);
       conoverloading p3 = new conoverloading("ABC",30,"ECE");
        p.display();
        p1.display();
        p2.display();
        p3.display();
    }
    
}
