package se.mentormatch.model;

public class JobSeeker extends User {
    public JobSeeker(String id, String name, String targetJob) {
        super(id, name, targetJob);
    }

    @Override
    public String getUserType() {
        return "Arbetssokande";
    }
}
