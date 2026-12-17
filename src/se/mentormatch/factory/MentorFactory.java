package se.mentormatch.factory;

import java.util.List;
import se.mentormatch.model.Mentor;

public class MentorFactory {
    public Mentor createMentor(String id, String name, String jobTitle, String industry,
                               int yearsOfExperience, String language, List<String> skills) {
        if (name == null || name.isBlank()
                || jobTitle == null || jobTitle.isBlank()
                || yearsOfExperience < 0) {
            throw new IllegalArgumentException("Ogiltiga mentordata");
        }
        return new Mentor(id, name, jobTitle, industry,
                yearsOfExperience, language, skills);
    }
}
