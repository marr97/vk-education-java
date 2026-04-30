package ru.vk.education.job.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.vk.education.job.domain.Vacancy;
import ru.vk.education.job.repository.JobRepository;

import java.util.List;
import java.util.Set;

@Service
public class JobService {
    private final JobRepository jobRepository;

    @Autowired
    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public void createVacancy(String vacancyName, String companyName, Set<String> tags, int exp) {
        jobRepository.saveVacancy(new Vacancy(vacancyName, companyName, tags, exp));
    }

    public List<Vacancy> getAllVacancies() {
        return jobRepository.getAllVacancies();
    }
}
