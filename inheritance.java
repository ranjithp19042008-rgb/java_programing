class employeeee{
    int emp_id =234512;
    String name = "abc";
    double salary = 20000.0;
    void displaydetails(){
        System.out.println(emp_id);
        System.out.println(name);
        System.out.println(salary);
    }
}
class developer extends employeeee{

}
class manager extends employeeee{

}
public class inheritance {
    public static void main(String[] args) {
        System.out.println("developer");
        developer d= new developer();
        d.displaydetails();
        System.out.println("manager");
        manager m = new manager();
        m.displaydetails();

    }
}
