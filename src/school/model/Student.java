package school.model;

public class Student extends Person {
    
    private String group;
    
    public Student(int id, String fullName, String group) {
        super(id, fullName);
        this.group = group;
    }

    @Override
    public String getRole() {
        return "student";
    }

    public String getGroup() {
        return group;
    }

    public void setGroup(String group) {
        this.group = group;
    }

    @Override
    public String toString() {
        return super.toString() + ", group: " + group;
    }    
}