package ru.vk.education.job.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ru.vk.education.job.domain.User;
import ru.vk.education.job.domain.Vacancy;
import ru.vk.education.job.service.JobService;
import ru.vk.education.job.web.dto.CreateJobRequest;

import java.util.List;

@RestController
public class JobController {
    private final JobService jobService;

    @Autowired
    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @PostMapping("/vacancies")
    public void createVacancy(@RequestBody CreateJobRequest vacancy) {
        jobService.createVacancy(vacancy.getVacancyName(), vacancy.getCompanyName(), vacancy.getTags(), vacancy.getRequiredExp());
    }

    @GetMapping("/vacancies")
    public List<Vacancy> getAllVacancies() {
        return jobService.getAllVacancies();
    }
}
