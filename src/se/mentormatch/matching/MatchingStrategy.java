package se.mentormatch.matching;

import java.util.List;
import se.mentormatch.model.Mentor;
import se.mentormatch.model.User;

public interface MatchingStrategy {
    List<Mentor> match(User user, List<Mentor> mentors);
}
