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
        System.out.println("\n=== Registrering ===");

        System.out.print("Ange ditt namn: ");
        String name = scanner.nextLine().trim();

        System.out.println("\nVälj användartyp:");
        System.out.println("1. Student");
        System.out.println("2. Arbetssökande");
        System.out.println("3. Karriärbytare");
        System.out.print("Ditt val: ");

        String type;
        while (true) {
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> type = "student";
                case "2" -> type = "arbetssokande";
                case "3" -> type = "karriarbytare";
                default -> {
                    System.out.print("Ogiltigt val. Välj 1, 2 eller 3: ");
                    continue;
                }
            }
            break;
        }

        System.out.println("\nVälj önskad jobbtitel:");
        System.out.println("1. Javautvecklare");
        System.out.println("2. Frontendutvecklare");
        System.out.println("3. Produktchef");
        System.out.println("4. Dataanalytiker");
        System.out.print("Ditt val: ");

        String targetJob;
        while (true) {
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> targetJob = "Javautvecklare";
                case "2" -> targetJob = "Frontendutvecklare";
                case "3" -> targetJob = "Produktchef";
                case "4" -> targetJob = "Dataanalytiker";
                default -> {
                    System.out.print("Ogiltigt val. Välj 1–4: ");
                    continue;
                }
            }
            break;
        }

        return facade.registerUser(type, "U1", name, targetJob);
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
        System.out.println("\n=== Filtrera mentorer ===");

        String jobTitle = chooseFilter(
                "Välj jobbtitel:",
                List.of("Javautvecklare", "Frontendutvecklare",
                        "Produktchef", "Dataanalytiker"));

        String skill = chooseFilter(
                "Välj kompetens:",
                List.of("Java", "Spring", "SQL", "JavaScript",
                        "React", "UX", "Python"));

        String industry = chooseFilter(
                "Välj bransch:",
                List.of("IT", "Teknik", "Finans"));

        String language = chooseFilter(
                "Välj språk:",
                List.of("Svenska", "Engelska"));

        List<Mentor> filtered = facade.findMatches(
                user, jobTitle, skill, industry, language);

        System.out.println("\n=== Sökresultat ===");

        if (filtered.isEmpty()) {
            System.out.println("Inga mentorer matchade dina val.");
        } else {
            printMentors(filtered);
        }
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
                8, "Svenska", List.of("Java", "Spring", "SQL")));
        repository.add(mentorFactory.createMentor(
                "M2", "Erik Karlsson", "Frontendutvecklare", "IT",
                6, "Svenska", List.of("JavaScript", "React", "UX")));
        repository.add(mentorFactory.createMentor(
                "M3", "Sara Lind", "Produktchef", "Teknik",
                10, "Engelska", List.of("Produktstrategi", "Agila metoder", "UX")));
        repository.add(mentorFactory.createMentor(
                "M4", "Jonas Berg", "Dataanalytiker", "Finans",
                7, "Svenska", List.of("Python", "SQL", "Business intelligence")));
    }

    private String normalize(String value) {
        return value == null ? "" : value.toLowerCase(Locale.ROOT).trim();
    }

    private String chooseFilter(String title, List<String> options) {
        System.out.println("\n" + title);

        for (int i = 0; i < options.size(); i++) {
            System.out.println((i + 1) + ". " + options.get(i));
        }

        System.out.println((options.size() + 1) + ". Alla");

        while (true) {
            System.out.print("Ditt val: ");
            String choice = scanner.nextLine().trim();

            try {
                int selected = Integer.parseInt(choice);

                if (selected == options.size() + 1) {
                    return "";
                }

                if (selected >= 1 && selected <= options.size()) {
                    return options.get(selected - 1);
                }
            } catch (NumberFormatException ignored) {
                // Ogiltig inmatning
            }

            System.out.println("Ogiltigt val. Försök igen.");
        }
    }
}
