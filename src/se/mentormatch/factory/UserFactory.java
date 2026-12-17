package se.mentormatch.factory;

import se.mentormatch.model.CareerChanger;
import se.mentormatch.model.JobSeeker;
import se.mentormatch.model.Student;
import se.mentormatch.model.User;

public class UserFactory {
    public User createUser(String type, String id, String name, String targetJob) {
        switch (type.toLowerCase()) {
            case "student":
                return new Student(id, name, targetJob);
            case "arbetssokande":
                return new JobSeeker(id, name, targetJob);
            case "karriarbytare":
                return new CareerChanger(id, name, targetJob);
            default:
                throw new IllegalArgumentException("Okand anvandartyp: " + type);
        }
    }
}
