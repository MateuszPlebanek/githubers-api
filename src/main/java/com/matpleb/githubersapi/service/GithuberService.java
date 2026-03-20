package com.matpleb.githubersapi.service;

import com.matpleb.githubersapi.model.Githuber;
import java.util.ArrayList;
import java.util.List;

public class GithuberService {

    private final List<Githuber> githubers = new ArrayList<>();
    private Long currentId = 1L;

    public GithuberService() {
        githubers.add(new Githuber(currentId++, "octocat"));
        githubers.add(new Githuber(currentId++, "torvalds"));
    }

    public List<Githuber> findAll() {
        return githubers;
    }

    public Githuber findByLogin(String login) {
        for (Githuber githuber : githubers) {
            if (githuber.getLogin().equalsIgnoreCase(login)) {
                return githuber;
            }
        }
        return null;
    }

    public Githuber findById(Long id) {
        for (Githuber githuber : githubers) {
            if (githuber.getId().equals(id)) {
                return githuber;
            }
        }
        return null;
    }

    public Githuber track(String login) {
        Githuber githuber = new Githuber(currentId++, login);
        githubers.add(githuber);
        return githuber;
    }

    public boolean untrack(Long id) {
        Githuber githuber = findById(id);

        if (githuber == null) {
            return false;
        }

        githubers.remove(githuber);
        return true;
    }
}
