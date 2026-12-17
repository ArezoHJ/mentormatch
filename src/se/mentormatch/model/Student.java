package se.mentormatch.model;

public class Student extends User {
    public Student(String id, String name, String targetJob) {
        super(id, name, targetJob);
    }

    @Override
    public String getUserType() {
        return "Student";
    }
}
