package com.matpleb.githubersapi.model;

public class Githuber {

    private Long id;
    private String login;

    public Githuber() {
    }

    public Githuber(Long id, String login) {
        this.id = id;
        this.login = login;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }
}