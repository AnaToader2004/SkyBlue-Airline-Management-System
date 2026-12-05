package com.agentie.statisticsexportservice.domain.export.dto;

public class UserDTO {

    private int id;

    private String username;

    private String email;

    private String tipUtilizator;

    public UserDTO() {
    }

    public UserDTO(
            int id,
            String username,
            String email,
            String tipUtilizator
    ) {

        this.id = id;
        this.username = username;
        this.email = email;
        this.tipUtilizator =
                tipUtilizator;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(
            String username
    ) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(
            String email
    ) {
        this.email = email;
    }

    public String getTipUtilizator() {
        return tipUtilizator;
    }

    public void setTipUtilizator(
            String tipUtilizator
    ) {
        this.tipUtilizator =
                tipUtilizator;
    }
}