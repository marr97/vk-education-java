package ru.vk.education.job.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.vk.education.job.domain.Match;
import ru.vk.education.job.domain.User;
import ru.vk.education.job.domain.Vacancy;
import ru.vk.education.job.repository.JobRepository;
import ru.vk.education.job.repository.UserRepository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class StatService {
    private final UserRepository userRepository;
    private final JobRepository jobRepository;

    @Autowired
    public StatService(UserRepository userRepository, JobRepository jobRepository) {
        this.userRepository = userRepository;
        this.jobRepository = jobRepository;
    }

    public List<Vacancy> getVacanciesByExp(int n) {
        List<Vacancy> vacancies = jobRepository.getAllVacancies();
        List<Vacancy> vacanciesExp;

        vacanciesExp = vacancies.stream()
                .filter(obj -> obj.getExp() >= n)
                .toList();

        return vacanciesExp.stream()
                .sorted(Comparator.comparing(Vacancy::getName))
                .toList();
    }

    public List<User> getUsersByMatchCount(int n) {
        List<User> users = userRepository.getAllUsers();
        List<Vacancy> vacancies = jobRepository.getAllVacancies();
        return users.stream()
                .filter(user -> {
                    long matchingVacanciesCount = vacancies.stream()
                            .filter(vacancy -> new Match(user, vacancy).countUserVacancyMatch() > 0)
                            .count();
                    return matchingVacanciesCount >= n;
                })
                .sorted(Comparator.comparing(User::getName))
                .toList();
    }

    public List<String> getTopSkills(int n) {
        List<String> topSkills;
        List<User> users = userRepository.getAllUsers();

        topSkills = users.stream()
                .flatMap(user -> user.getSkills().stream())
                .collect(Collectors.groupingBy(v -> v, Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(n)
                .map(Map.Entry::getKey)
                .toList();

        return topSkills.stream()
                .sorted()
                .toList();
    }
}
