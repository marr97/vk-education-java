package ru.vk.education.job;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class User {
    private final String name;
    private Set<String> skills = new HashSet<>();
    private final int exp;

    public User(String name, Set<String> skills, int exp) {
        this.name = name;
        this.skills = skills;
        this.exp = exp;
    }

    public String getName() {
        return name;
    }
    public Set<String> getSkills() {
        return skills;
    }
    public int getExp() {
        return exp;
    }

    @Override
    public String toString() {
        return name + ' ' + String.join(",", skills.stream().sorted().toList()) + ' ' + exp;
    }
}
