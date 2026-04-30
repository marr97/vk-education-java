package ru.vk.education.job.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import ru.vk.education.job.domain.Vacancy;
import ru.vk.education.job.service.SuggestService;

import java.util.List;

@RestController
public class SuggestController {
    private final SuggestService suggestService;

    @Autowired
    public SuggestController(SuggestService suggestService) {
        this.suggestService = suggestService;
    }

    @GetMapping("/suggestions/{userName}")
    public List<Vacancy> getSuggestions(@PathVariable String userName) {
        return suggestService.getSuggestions(userName);
    }
}
