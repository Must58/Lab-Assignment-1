import java.util.Scanner;
public class Student {
    private String name;
    private int mark;
    public  void input() {
        Scanner students = new Scanner(System.in);
            this.name = students.next();
            this.mark = students.nextInt();
    }
    public int getMark(){
        return mark;
    }
    public String getName(){
        return name;
    }
}
