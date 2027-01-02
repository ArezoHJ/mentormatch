package se.mentormatch.facade;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import se.mentormatch.factory.UserFactory;
import se.mentormatch.matching.MentorMatcher;
import se.mentormatch.model.Mentor;
import se.mentormatch.model.User;
import se.mentormatch.repository.MentorRepository;

public class MentorMatchFacade {
    private final UserFactory userFactory;
    private final MentorRepository mentorRepository;
    private final MentorMatcher mentorMatcher;

    public MentorMatchFacade(UserFactory userFactory,
                             MentorRepository mentorRepository,
                             MentorMatcher mentorMatcher) {
        this.userFactory = userFactory;
        this.mentorRepository = mentorRepository;
        this.mentorMatcher = mentorMatcher;
    }

    public User registerUser(String type, String id,
                             String name, String targetJob) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Namnet far inte vara tomt.");
        }
        if (targetJob == null || targetJob.isBlank()) {
            throw new IllegalArgumentException(
                    "Onskad jobbtitel far inte vara tom.");
        }
        return userFactory.createUser(type, id, name, targetJob);
    }

    public List<Mentor> findMatches(User user) {
        return mentorMatcher.findMatches(
                user, mentorRepository.findAll());
    }

    public List<Mentor> findMatches(User user,
                                    String jobTitleFilter,
                                    String skillFilter) {
        List<Mentor> matches = findMatches(user);
        List<Mentor> filtered = new ArrayList<>();
        String normalizedJobFilter = normalize(jobTitleFilter);
        String normalizedSkillFilter = normalize(skillFilter);

        for (Mentor mentor : matches) {
            boolean jobMatches = normalizedJobFilter.isBlank()
                    || normalize(mentor.getJobTitle())
                    .contains(normalizedJobFilter);
            boolean skillMatches = normalizedSkillFilter.isBlank()
                    || mentor.getSkills().stream()
                    .map(this::normalize)
                    .anyMatch(skill ->
                            skill.contains(normalizedSkillFilter));

            if (jobMatches && skillMatches) {
                filtered.add(mentor);
            }
        }
        return filtered;
    }

    public List<Mentor> findMatches(User user,
                                    String jobTitleFilter,
                                    String skillFilter,
                                    String industryFilter,
                                    String languageFilter) {

        List<Mentor> matches = findMatches(user);
        List<Mentor> filtered = new ArrayList<>();

        String normalizedJob = normalize(jobTitleFilter);
        String normalizedSkill = normalize(skillFilter);
        String normalizedIndustry = normalize(industryFilter);
        String normalizedLanguage = normalize(languageFilter);

        for (Mentor mentor : matches) {

            boolean jobMatches = normalizedJob.isBlank()
                    || normalize(mentor.getJobTitle()).contains(normalizedJob);

            boolean skillMatches = normalizedSkill.isBlank()
                    || mentor.getSkills().stream()
                    .map(this::normalize)
                    .anyMatch(skill -> skill.contains(normalizedSkill));

            boolean industryMatches = normalizedIndustry.isBlank()
                    || normalize(mentor.getIndustry()).contains(normalizedIndustry);

            boolean languageMatches = normalizedLanguage.isBlank()
                    || normalize(mentor.getLanguage()).contains(normalizedLanguage);

            if (jobMatches && skillMatches && industryMatches && languageMatches) {
                filtered.add(mentor);
            }
        }

        return filtered;
    }


    public List<Mentor> getAllMentors() {
        return mentorRepository.findAll();
    }

    private String normalize(String value) {
        return value == null
                ? ""
                : value.toLowerCase(Locale.ROOT).trim();
    }
}
