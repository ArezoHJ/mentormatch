package se.mentormatch.model;

public abstract class User {
    private final String id;
    private final String name;
    private String targetJob;

    protected User(String id, String name, String targetJob) {
        this.id = id;
        this.name = name;
        this.targetJob = targetJob;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getTargetJob() {
        return targetJob;
    }

    public void setTargetJob(String targetJob) {
        this.targetJob = targetJob;
    }

    public abstract String getUserType();
}
