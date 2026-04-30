package ru.vk.education.job.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.vk.education.job.domain.Match;
import ru.vk.education.job.domain.Vacancy;
import ru.vk.education.job.repository.JobRepository;
import ru.vk.education.job.repository.UserRepository;

import java.util.Collections;
import java.util.List;

@Service
public class SuggestService {
    private final UserRepository userRepository;
    private final JobRepository jobRepository;

    @Autowired
    public SuggestService(UserRepository userRepository, JobRepository jobRepository) {
        this.userRepository = userRepository;
        this.jobRepository = jobRepository;
    }

    public List<Vacancy> getSuggestions(String userName) {
        return userRepository.findByName(userName)
                .map(user -> {
                    List<Vacancy> vacancies = jobRepository.getAllVacancies();
                    return  vacancies.stream()
                            .sorted((job1, job2) -> {
                                        double score1 = new Match(user, job1).countUserVacancyMatch();
                                        double score2 = new Match(user, job2).countUserVacancyMatch();
                                        return Double.compare(score2, score1);
                                    }
                            )
                            .limit(2)
                            .toList();
                })
        .orElse(Collections.emptyList());
    }
}
