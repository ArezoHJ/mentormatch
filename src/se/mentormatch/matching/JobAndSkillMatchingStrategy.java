package se.mentormatch.matching;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import se.mentormatch.model.Mentor;
import se.mentormatch.model.User;

public class JobAndSkillMatchingStrategy implements MatchingStrategy {
    @Override
    public List<Mentor> match(User user, List<Mentor> mentors) {
        String target = normalize(user.getTargetJob());
        List<MentorMatch> matches = new ArrayList<>();

        for (Mentor mentor : mentors) {
            int score = 0;
            if (normalize(mentor.getJobTitle()).equals(target)) {
                score += 10;
            } else if (normalize(mentor.getJobTitle()).contains(target)
                    || target.contains(normalize(mentor.getJobTitle()))) {
                score += 5;
            }
            for (String skill : mentor.getSkills()) {
                if (normalize(skill).contains(target)
                        || target.contains(normalize(skill))) {
                    score += 2;
                }
            }
            if (score > 0) {
                matches.add(new MentorMatch(mentor, score));
            }
        }

        matches.sort(Comparator.comparingInt(MentorMatch::score).reversed());
        List<Mentor> result = new ArrayList<>();
        for (MentorMatch match : matches) {
            result.add(match.mentor());
        }
        return result;
    }

    private String normalize(String value) {
        return value == null ? "" : value.toLowerCase(Locale.ROOT).trim();
    }

    private record MentorMatch(Mentor mentor, int score) {
    }
}
