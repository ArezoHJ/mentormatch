package se.mentormatch.repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import se.mentormatch.model.Mentor;

public class InMemoryMentorRepository implements MentorRepository {
    private final List<Mentor> mentors = new ArrayList<>();

    @Override
    public void add(Mentor mentor) {
        mentors.add(mentor);
    }

    @Override
    public List<Mentor> findAll() {
        return Collections.unmodifiableList(mentors);
    }
}
