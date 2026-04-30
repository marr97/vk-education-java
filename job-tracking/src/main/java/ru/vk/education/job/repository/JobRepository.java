package ru.vk.education.job.repository;

import org.springframework.stereotype.Repository;
import ru.vk.education.job.domain.Vacancy;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class JobRepository {
    private final List<Vacancy> vacancies = new CopyOnWriteArrayList<>();

    public void saveVacancy(Vacancy vacancy) {
        vacancies.add(vacancy);
    }

    public List<Vacancy> getAllVacancies() {
        return vacancies;
    }

}