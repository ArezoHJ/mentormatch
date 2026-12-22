import java.util.List;
import se.mentormatch.factory.MentorFactory;
import se.mentormatch.factory.UserFactory;
import se.mentormatch.matching.JobAndSkillMatchingStrategy;
import se.mentormatch.matching.MentorMatcher;
import se.mentormatch.model.Mentor;
import se.mentormatch.model.User;
import se.mentormatch.facade.MentorMatchFacade;
import se.mentormatch.repository.InMemoryMentorRepository;

public class TestMentorMatch {
    public static void main(String[] args) {
        UserFactory userFactory = new UserFactory();
        MentorFactory mentorFactory = new MentorFactory();

        User user = userFactory.createUser(
                "student", "U1", "Testanvandare", "Javautvecklare");
        Mentor mentor = mentorFactory.createMentor(
                "M1", "Anna", "Javautvecklare", "IT",
                8, "Svenska", List.of("Java", "Spring"),"anna@email.se");

        MentorMatcher matcher =
                new MentorMatcher(new JobAndSkillMatchingStrategy());
        InMemoryMentorRepository repository =
                new InMemoryMentorRepository();
        repository.add(mentor);
        MentorMatchFacade facade =
                new MentorMatchFacade(userFactory, repository, matcher);
        List<Mentor> matches = facade.findMatches(user);

        if (matches.size() != 1) {
            throw new AssertionError("Forvantade en mentor i resultatet");
        }
        if (!"Student".equals(user.getUserType())) {
            throw new AssertionError("Factory skapade fel anvandartyp");
        }
        System.out.println("Alla tester godkanda.");
    }
}
