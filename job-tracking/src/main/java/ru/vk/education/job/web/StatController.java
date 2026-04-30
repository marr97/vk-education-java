package ru.vk.education.job.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.vk.education.job.domain.User;
import ru.vk.education.job.domain.Vacancy;
import ru.vk.education.job.service.StatService;

import java.util.List;

@RestController
@RequestMapping("/stat")
public class StatController {
    private final StatService statService;

    @Autowired
    public StatController(StatService statService) {
        this.statService = statService;
    }

    @GetMapping("/exp")
    public List<Vacancy> getVacanciesWithExperience(@RequestParam("n") int n) {
        return statService.getVacanciesByExp(n);
    }

    @GetMapping("/match")
    public List<User> getUsersWithMatches(@RequestParam("n") int n) {
        return statService.getUsersByMatchCount(n);
    }

    @GetMapping("/top-skills")
    public List<String> getTopSkills(@RequestParam("n") int n) {
        return statService.getTopSkills(n);
    }
}
