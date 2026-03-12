package ru.vk.education.job;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Vacancy {
    private final String name;
    private final String company;
    private Set<String> tags = new HashSet<>();
    private final int requiredExp;

    public Vacancy(String name, String company, Set<String> tags, int requiredExp) {
        this.name = name;
        this.company = company;
        this.tags = tags;
        this.requiredExp = requiredExp;
    }

    public String getName() {
        return name;
    }
    public String getCompany() {
        return company;
    }
    public Set<String> getTags() {
        return tags;
    }
    public int getExp() {
        return requiredExp;
    }

    @Override
    public String toString() {
        return name + " at " + company;
    }
}
