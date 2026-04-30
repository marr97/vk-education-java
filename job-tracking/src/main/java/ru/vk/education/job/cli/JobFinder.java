package ru.vk.education.job.cli;

import ru.vk.education.job.domain.Match;
import ru.vk.education.job.domain.User;
import ru.vk.education.job.domain.Vacancy;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class JobFinder implements Runnable {
    private final List<User> users;
    private final List<Vacancy> vacancies;

    public JobFinder(List<User> users, List<Vacancy> vacancies) {
        this.users = users;
        this.vacancies = vacancies;
    }

    @Override
    public void run() {
        if (users.isEmpty() || vacancies.isEmpty()) {
            return;
        }

        for (User user: users) {
            Optional<Vacancy> bestVacancy = vacancies.stream()
                    .max(Comparator.comparing(vacancy -> new Match(user, vacancy).countUserVacancyMatch()));
            bestVacancy.ifPresent(vacancy -> {
                double score = new Match(user, vacancy).countUserVacancyMatch();
                if (score > 0) {
                    System.out.println(user.getName() + ", лучшее предложение — " + vacancy.toString());
                }
            });
        }
    }
}
