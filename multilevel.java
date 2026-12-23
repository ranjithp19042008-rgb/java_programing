class school{
    String st_name = "abc";
    void details(){
        System.out.println(st_name);
    }
}
class teacher extends school{
    
    void details2(){
        System.out.println("welcome");
    }
}
class stud extends teacher{

}
public class multilevel {
    public static void main(String[] args) {
        stud s = new stud();
        s.details();
        s.details2();
    }
}
