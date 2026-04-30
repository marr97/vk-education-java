package ru.vk.education.job.cli;

import ru.vk.education.job.domain.Match;
import ru.vk.education.job.domain.User;
import ru.vk.education.job.domain.Vacancy;

import java.io.IOException;
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;

public class CliApplication {

    static List<User> users = new CopyOnWriteArrayList<>();
    static List<Vacancy> vacancies = new CopyOnWriteArrayList<>();
    private static final FileService fileService = new FileService("history.txt");

    public static void main(String[] args) throws IOException {

            List<String> savedCommands = fileService.getCommands();

            for (String savedCommand : savedCommands) {
                Scanner line = new Scanner(savedCommand);

                line.useDelimiter("[ ,=]+|--");

                String command = line.next();

                switch (command) {
                    case "user":
                        addUser(line);
                        break;
                    case "job":
                        addVacancy(line);
                        break;
                }
            }

            ScheduledExecutorService executor = Executors.newSingleThreadScheduledExecutor();
            JobFinder jobFinder = new JobFinder(users, vacancies);
            executor.scheduleAtFixedRate(jobFinder, 0, 10, TimeUnit.SECONDS);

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
                    case "history":
                        printHistory();
                        break;
                    case "stat":
                        printStat(line);
                        break;
                    case "exit":
                        executor.shutdown();
                        try {
                            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                                executor.shutdownNow();

                                if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                                    System.err.println("Executor did not terminate.");
                                }
                            }

                        } catch (InterruptedException e) {
                            executor.shutdownNow();
                            Thread.currentThread().interrupt();
                        }
                        System.exit(0);
                }

                fileService.saveCommand(inputLine);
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
                            double score1 = new Match(userMatch, job1).countUserVacancyMatch();
                            double score2 = new Match(userMatch, job2).countUserVacancyMatch();
                            return Double.compare(score2, score1);
                        }
                )
                .limit(2)
                .toList();
        topVacancies
                .forEach(System.out::println);
    }

    public static void printHistory() throws IOException {
        List<String> commandList = fileService.getCommands();
        for (String command: commandList) {
            System.out.println(command);
        }
    }

    public static void printStat(Scanner line) {
        while (line.hasNext()) {
            String token = line.next();

            switch (token) {
                case "exp" -> {
                    int N = line.nextInt();
                    List<Vacancy> vacanciesExp;

                    vacanciesExp = vacancies.stream()
                            .filter(obj -> obj.getExp() >= N)
                            .toList();

                    vacanciesExp.stream()
                            .sorted(Comparator.comparing(Vacancy::getName))
                            .forEach(System.out::println);

                }
                case "match" -> {
                    int N = line.nextInt();

                    users.stream()
                            .filter(user -> {
                                long matchingVacanciesCount = vacancies.stream()
                                                .filter(vacancy -> new Match(user, vacancy).countUserVacancyMatch() > 0)
                                                .count();
                                return matchingVacanciesCount >= N;
                            })
                            .sorted(Comparator.comparing(User::getName))
                            .forEach(System.out::println);

                }
                case "top-skills" -> {
                    int N = line.nextInt();
                    List<String> topSkills;

                    topSkills = users.stream()
                            .flatMap(user -> user.getSkills().stream())
                            .collect(Collectors.groupingBy(v -> v, Collectors.counting()))
                            .entrySet().stream()
                            .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                            .limit(N)
                            .map(Map.Entry::getKey)
                            .toList();

                    topSkills.stream()
                            .sorted()
                            .forEach(System.out::println);

                }
            }
        }
    }


}