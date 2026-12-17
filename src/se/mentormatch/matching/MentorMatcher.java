package se.mentormatch.matching;

import java.util.List;
import se.mentormatch.model.Mentor;
import se.mentormatch.model.User;

public class MentorMatcher {
    private MatchingStrategy strategy;

    public MentorMatcher(MatchingStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(MatchingStrategy strategy) {
        this.strategy = strategy;
    }

    public List<Mentor> findMatches(User user, List<Mentor> mentors) {
        return strategy.match(user, mentors);
    }
}
