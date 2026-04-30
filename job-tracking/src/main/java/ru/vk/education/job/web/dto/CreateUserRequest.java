package ru.vk.education.job.web.dto;

import java.util.Set;

public class CreateUserRequest {
    private String userName;
    private Set<String> userSkills;
    private int userExp;

    public String getUserName() {
        return userName;
    }

    public Set<String> getUserSkills() {
        return userSkills;
    }

    public int getUserExp() {
        return userExp;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setUserExp(int userExp) {
        this.userExp = userExp;
    }

    public void setUserSkills(Set<String> userSkills) {
        this.userSkills = userSkills;
    }
}
