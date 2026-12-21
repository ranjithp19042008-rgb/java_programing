class emp {
    String name;
    int age;
    double salary;
    emp(){
        this.name="abc";
        this.age=56;
        this.salary=50000.0;
    }
    void display(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(salary);
    } 
    public static void main(String[] args) {
        emp e = new emp();
        e.display();
    }  
}
