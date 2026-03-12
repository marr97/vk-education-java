package ru.vk.education.job;

import java.util.*;

public class Main {

    static List<User> users = new ArrayList<>();
    static List<Vacancy> vacancies = new ArrayList<>();

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (input.hasNext()) {
            String inputLine = input.nextLine();
            Scanner line = new Scanner(inputLine);
            line.useDelimiter("[ ,=]+|--");

            String command = line.next();

            switch (command) {
                case "user":
                    addUser(line);
                    break;
                case "user-list":
                    printUsers();
                    break;
                case "job":
                    addVacancy(line);
                    break;
                case "job-list":
                    printVacancies();
                    break;
                case "suggest":
                    suggest(line);
                    break;
                case "exit":
                    System.exit(0);
            }
        }

    }

    public static void addUser(Scanner line) {
        String userName = line.next();

        if (users.stream().anyMatch(x -> x.getName().equals(userName))) {
            return;
        }

        Set<String> skills = new HashSet<>();
        int exp = 0;

        while (line.hasNext()) {
            String token = line.next();
            if (token.equals("skills")) {
                while (line.hasNext()) {
                    String skill = line.next();
                    if (skill.equals("exp")) {
                        exp = line.nextInt();
                        break;
                    }
                    if (!skill.isBlank()) {
                        skills.add(skill);
                    }
                }
            } else if (token.equals("exp")) {
                exp = line.nextInt();
            }
        }

        users.add(new User(userName, skills, exp));
    }

    public static void printUsers() {
        users.stream()
                .sorted(Comparator.comparing(User::getName))
                .forEach(System.out::println);
    }

    public static void addVacancy(Scanner line) {
        String vacancyName = line.next();
        if (vacancies.stream().anyMatch(x -> x.getName().equals(vacancyName))) {
            return;
        }
        String companyName = "";
        Set<String> tags = new HashSet<>();
        int exp = 0;

        while (line.hasNext()) {
            String token = line.next();
            if (token.equals("tags")) {
                while (line.hasNext()) {
                    String tag = line.next();
                    if (tag.equals("exp")) {
                        exp = line.nextInt();
                        break;
                    }
                    if (tag.equals("company")) {
                        companyName = line.next();
                        break;
                    }
                    if (!tag.isBlank()) {
                        tags.add(tag);
                    }
                }
            } else if (token.equals("exp")) {
                exp = line.nextInt();
            } else if (token.equals("company")) {
                companyName = line.next();
            }
        }

        vacancies.add(new Vacancy(vacancyName, companyName, tags, exp));

    }

    public static void printVacancies() {
        vacancies.stream()
                .sorted(Comparator.comparing(Vacancy::getName))
                .forEach(System.out::println);
    }

    public static void suggest(Scanner input) {
        String userName = input.next();
        User userMatch = users.stream()
                .filter(x -> x.getName().equals(userName))
                .findFirst()
                .orElse(null);

        if (userMatch == null) {
            return;
        }

        List<Vacancy> topVacancies = vacancies.stream()
                .sorted((job1, job2) -> {
                            double score1 = new Match(userMatch, job1).countMatch();
                            double score2 = new Match(userMatch, job2).countMatch();
                            return Double.compare(score2, score1);
                        }
                )
                .limit(2)
                .toList();
        topVacancies
                .forEach(System.out::println);
    }
}