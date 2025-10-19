package com.bomfim.api.domain;


public final class EmailContactEntity extends ContactEntity {

    private String email;

    public EmailContactEntity(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getType() {
        return "email";
    }
}
