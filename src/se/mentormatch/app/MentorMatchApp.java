package se.mentormatch.app;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import se.mentormatch.factory.MentorFactory;
import se.mentormatch.factory.UserFactory;
import se.mentormatch.matching.JobAndSkillMatchingStrategy;
import se.mentormatch.matching.MentorMatcher;
import se.mentormatch.facade.MentorMatchFacade;
import se.mentormatch.model.Mentor;
import se.mentormatch.model.User;
import se.mentormatch.repository.InMemoryMentorRepository;
import se.mentormatch.repository.MentorRepository;

public class MentorMatchApp {
    private final Scanner scanner = new Scanner(System.in);
    private final MentorRepository repository = new InMemoryMentorRepository();
    private final MentorFactory mentorFactory = new MentorFactory();
    private final UserFactory userFactory = new UserFactory();
    private final MentorMatcher matcher =
            new MentorMatcher(new JobAndSkillMatchingStrategy());
    private MentorMatchFacade facade;

    public void run() {
        seedMentors();
        facade = new MentorMatchFacade(
                userFactory, repository, matcher);
        System.out.println("=== MentorMatch ===");

        User user = registerUser();
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> showMatches(user, null, null);
                case "2" -> filterAndShow(user);
                case "3" -> showAllMentors();
                case "4" -> running = false;
                default -> System.out.println("Ogiltigt val.");
            }
        }
        System.out.println("Tack for att du anvande MentorMatch!");
    }

    private User registerUser() {
        System.out.print("Namn: ");
        String name = scanner.nextLine().trim();

        System.out.print("Anvandartyp (student, arbetssokande, karriarbytare): ");
        String type = scanner.nextLine().trim();

        System.out.print("Onskad jobbtitel: ");
        String targetJob = scanner.nextLine().trim();

        try {
            return facade.registerUser(type, "U1", name, targetJob);
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
            return facade.registerUser("student", "U1", name, targetJob);
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("1. Visa matchade mentorer");
        System.out.println("2. Filtrera mentorer");
        System.out.println("3. Visa alla mentorer");
        System.out.println("4. Avsluta");
        System.out.print("Val: ");
    }

    private void filterAndShow(User user) {
        System.out.print("Filtrera pa jobbtitel (tomt = inget filter): ");
        String jobTitle = scanner.nextLine().trim();
        System.out.print("Filtrera pa kompetens (tomt = inget filter): ");
        String skill = scanner.nextLine().trim();
        showMatches(user, normalize(jobTitle), normalize(skill));
    }

    private void showMatches(User user, String jobFilter, String skillFilter) {
        List<Mentor> filtered =
                facade.findMatches(user, jobFilter, skillFilter);

        if (filtered.isEmpty()) {
            System.out.println("Inga mentorer matchade dina val.");
        } else {
            printMentors(filtered);
        }
    }

    private void showAllMentors() {
        printMentors(facade.getAllMentors());
    }

    private void printMentors(List<Mentor> mentors) {
        System.out.println();
        for (int i = 0; i < mentors.size(); i++) {
            System.out.println((i + 1) + ". " + mentors.get(i));
        }
    }

    private void seedMentors() {
        repository.add(mentorFactory.createMentor(
                "M1", "Anna Andersson", "Javautvecklare", "IT",
                8, "Svenska", List.of("Java", "Spring", "SQL"),"anna@email.se"));
        repository.add(mentorFactory.createMentor(
                "M2", "Erik Karlsson", "Frontendutvecklare", "IT",
                6, "Svenska", List.of("JavaScript", "React", "UX"), "erik@email.se"));
        repository.add(mentorFactory.createMentor(
                "M3", "Sara Lind", "Produktchef", "Teknik",
                10, "Engelska", List.of("Produktstrategi", "Agila metoder", "UX"),"sara@email.se"));
        repository.add(mentorFactory.createMentor(
                "M4", "Jonas Berg", "Dataanalytiker", "Finans",
                7, "Svenska", List.of("Python", "SQL", "Business intelligence"), "jonas@email.se"));
    }

    private String normalize(String value) {
        return value == null ? "" : value.toLowerCase(Locale.ROOT).trim();
    }
}
