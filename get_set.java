class Student {
    private String name;
    private int marks;
    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
    public void setMarks(int marks){
        this.marks = marks;
    }
    public int getMarks(){
        return marks;
    }
}
public class get_set{
    public static void main(String[] args) {
        Student gs = new Student();
        gs.setName("ABC");
        gs.setMarks(97);
        System.out.println(gs.getName());
         System.out.println(gs.getMarks());
         
    }


}
    
