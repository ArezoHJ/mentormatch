package se.mentormatch.repository;

import java.util.List;
import se.mentormatch.model.Mentor;

public interface MentorRepository {
    void add(Mentor mentor);
    List<Mentor> findAll();
}
