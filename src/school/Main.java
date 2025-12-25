package school;
import java.util.*;
import school.model.*;
public class Main {
    public static void main(String[] lol) {
        Student student1 = new Student(1, "petya", "1B");
        Student student2 = new Student(2, "vanya", "2B");
        System.out.println(student1);
        System.out.println(student2);

        Teacher teacher1 = new Teacher(1, "matematichka", "mat");
        Teacher teacher2 = new Teacher(2, "matematichka2", "mat");
        System.out.println(teacher1);
        System.out.println(teacher2);     
        
        Grade grade1 = new Grade(1, 1, "mat", 1, "2025");
        Grade grade2 = new Grade(2, 3, "rus", 1, "2024");
        System.out.println(grade1);
        System.out.println(grade2);

        System.out.println("гет сет");
        student1.setGroup("3B");
        System.out.println(student1.getGroup());
        grade1.setValue(5);
        System.out.println(grade1.getValue());

        System.out.println("полиморфизмы");
        List<Person> people = new ArrayList<Person>();
        people.add(student1);
        people.add(student2);
        people.add(teacher1);
        people.add(teacher2);
        for (Person p : people) {
            System.out.println(p);
        }
    }     
}