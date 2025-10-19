package com.bomfim.api.domain;


public final class PhoneContactEntity extends ContactEntity {

    private String phoneNumber;

    public PhoneContactEntity(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String getType() {
        return "phone";
    }

}
