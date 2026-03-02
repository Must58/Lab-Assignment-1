import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            ArrayList<Student> array = new ArrayList<Student>();
            Scanner students = new Scanner(System.in);
            System.out.println("Enter 5-10 students: ");
            int count = students.nextInt();
            if(count>=5&&count<=10) {
                for (int i = 1; i <= count; i++) {
                    System.out.println("Enter student and mark: " + i);
                    Student student = new Student();
                    student.input();
                    array.add(student);
                }
            }
            for (Student s : array) {
                if (s.getMark() >= 40) {
                    System.out.println("The name: " + s.getName() + " The mark: " + s.getMark());
                }
            }
        }
        catch(Exception e){
            System.out.println("Error "+e);
        }
    }
}