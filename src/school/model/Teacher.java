package school.model;

public class Teacher extends Person {
    
    private String subject;
    
    public Teacher(int id, String fullName, String subject) {
        super(id, fullName);
        this.subject = subject;
    }

    @Override
    public String getRole() {
        return "teacher";
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    @Override
    public String toString() {
        return super.toString() + ", subject: " + subject;
    }        
}