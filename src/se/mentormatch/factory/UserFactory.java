package se.mentormatch.factory;

import se.mentormatch.model.*;

public class UserFactory {
    public User createUser(UserType type, String id, String name, String targetJob) {
        switch (type) {
            case STUDENT:
                return new Student(id, name, targetJob);
            case JOB_SEEKER:
                return new JobSeeker(id, name, targetJob);
            case CAREER_CHANGER:
                return new CareerChanger(id, name, targetJob);
            default:
                throw new IllegalArgumentException("Okand anvandartyp: " + type);
        }
    }
}
