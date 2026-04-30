package ru.vk.education.job.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import ru.vk.education.job.domain.Match;
import ru.vk.education.job.domain.User;
import ru.vk.education.job.domain.Vacancy;
import ru.vk.education.job.repository.JobRepository;
import ru.vk.education.job.repository.UserRepository;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Component
public class ScheduledJobFinder {
    private final UserRepository userRepository;
    private final JobRepository jobRepository;

    @Autowired
    public ScheduledJobFinder(UserRepository userRepository, JobRepository jobRepository) {
        this.userRepository = userRepository;
        this.jobRepository = jobRepository;
    }

    @Scheduled(fixedRate = 60000)
    public void findAndReportBestJobs() {
        List<User> users = userRepository.getAllUsers();
        List<Vacancy> vacancies = jobRepository.getAllVacancies();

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
