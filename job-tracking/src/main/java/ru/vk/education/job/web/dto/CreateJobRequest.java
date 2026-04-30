package ru.vk.education.job.web.dto;

import java.util.Set;

public class CreateJobRequest {
    private String vacancyName;
    private String companyName;
    private Set<String> tags;
    private int requiredExp;

    public String getVacancyName() {
        return vacancyName;
    }

    public String getCompanyName() {
        return companyName;
    }

    public Set<String> getTags() {
        return tags;
    }

    public int getRequiredExp() {
        return requiredExp;
    }

    public void setVacancyName(String vacancyName) {
        this.vacancyName = vacancyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public void setTags(Set<String> tags) {
        this.tags = tags;
    }

    public void setRequiredExp(int requiredExp) {
        this.requiredExp = requiredExp;
    }
}
