# MentorMatch

MentorMatch är en körbar Java-applikation som kopplar samman användare med mentorer utifrån önskad jobbtitel, bransch, erfarenhet, språk och kompetenser.

## Körning

Kräver Java 17 eller senare.

```bash
javac -d out $(find src -name "*.java")
java -cp out Main
```

Testfunktion:

```bash
java -cp out TestMentorMatch
```

## Design

- **Arv:** `Student`, `JobSeeker` och `CareerChanger` ärver från `User`.
- **Factory-mönster:** `UserFactory` och `MentorFactory` centraliserar skapandet av användare och mentorer.
- **Strategy-mönster:** `MatchingStrategy` gör det möjligt att byta matchningsalgoritm. `JobAndSkillMatchingStrategy` är nuvarande implementation.
- **Repository-mönster:** `MentorRepository` separerar datalagring från affärslogik. `InMemoryMentorRepository` används i prototypen.
- **Facade-mönster:** `MentorMatchFacade` ger konsolappen ett enkelt gränssnitt för registrering, matchning, filtrering och hämtning av mentorer.

## Diagram

- [Klassdiagram](docs/class-diagram.puml)
- [Use-case-diagram](docs/use-case-diagram.puml)

## Kravspecifikation

| Nr | Typ | Krav | Prioritet |
|---|---|---|---|
| F1 | Funktionellt | Användaren ska kunna ange namn, användartyp och önskad jobbtitel. | Hög |
| F2 | Funktionellt | Systemet ska skapa användaren med rätt underklass via en factory. | Hög |
| F3 | Funktionellt | Mentorer ska kunna visas i en kurerad lista. | Hög |
| F4 | Funktionellt | Matchningen ska prioritera mentorer som matchar måljobbet och relevanta kompetenser. | Hög |
| F5 | Funktionellt | Användaren ska kunna filtrera på jobbtitel. | Hög |
| F6 | Funktionellt | Användaren ska kunna filtrera på kompetens. | Medel |
| F7 | Funktionellt | Systemet ska visa mentorens titel, bransch, erfarenhet, språk och kompetenser. | Hög |
| F8 | Funktionellt | Systemet ska visa en tydlig anvisning om inga mentorer matchar. | Medel |
| N1 | Icke-funktionellt | Programmet ska starta och vara körbart på Java 17. | Hög |
| N2 | Icke-funktionellt | Ohanterliga inmatningar ska ge tydligt felmeddelande utan att krascha. | Hög |
| N3 | Icke-funktionellt | Koden ska följa tydlig paketstruktur och OOP-principer. | Hög |
| N4 | Icke-funktionellt | Matchningsresultatet ska visas inom 2 sekunder för prototypens datamängd. | Låg |

## Begränsningar

- Konsolgränssnitt används; ingen Swing- eller mobilimplementation krävs i prototypen.
- Mentordata lagras i minnet och finns inte kvar efter avslutad körning.
- Matchningen är regelbaserad och inte AI-baserad.
- Applikationen har inga externa användarkonton eller kontakttjänster.
- Prototypen är avsedd för utbildningsmiljö.
