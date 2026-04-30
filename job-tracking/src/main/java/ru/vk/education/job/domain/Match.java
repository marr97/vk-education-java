package ru.vk.education.job.domain;

import java.util.HashSet;
import java.util.Set;

public class Match {
    private final User user;
    private final Vacancy vacancy;

    public Match(User user, Vacancy vacancy) {
        this.user = user;
        this.vacancy = vacancy;
    }

    public double countUserVacancyMatch() {
        double matchDegree = 0;
        Set<String> userSkillSet = new HashSet<>(user.getSkills());
        matchDegree = vacancy.getTags().stream().filter(userSkillSet::contains).count();

        if (user.getExp() < vacancy.getExp()) {
            matchDegree /= 2.0;
        }

        return matchDegree;
    }

}
