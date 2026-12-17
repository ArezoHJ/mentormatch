package se.mentormatch.model;

public class CareerChanger extends User {
    public CareerChanger(String id, String name, String targetJob) {
        super(id, name, targetJob);
    }

    @Override
    public String getUserType() {
        return "Karriarbytare";
    }
}
