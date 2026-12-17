package se.mentormatch.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Mentor {
    private final String id;
    private final String name;
    private final String jobTitle;
    private final String industry;
    private final int yearsOfExperience;
    private final String language;
    private final List<String> skills;

    public Mentor(String id, String name, String jobTitle, String industry,
                  int yearsOfExperience, String language, List<String> skills) {
        this.id = id;
        this.name = name;
        this.jobTitle = jobTitle;
        this.industry = industry;
        this.yearsOfExperience = yearsOfExperience;
        this.language = language;
        this.skills = new ArrayList<>(skills);
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getJobTitle() { return jobTitle; }
    public String getIndustry() { return industry; }
    public int getYearsOfExperience() { return yearsOfExperience; }
    public String getLanguage() { return language; }
    public List<String> getSkills() { return Collections.unmodifiableList(skills); }

    @Override
    public String toString() {
        return name + " - " + jobTitle + " (" + industry + "), "
                + yearsOfExperience + " ar erfarenhet, " + language
                + ", kompetenser: " + String.join(", ", skills);
    }
}
