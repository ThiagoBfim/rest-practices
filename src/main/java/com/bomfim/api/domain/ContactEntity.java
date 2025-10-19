package com.bomfim.api.domain;


public abstract sealed class ContactEntity permits EmailContactEntity, PhoneContactEntity {

    public abstract String getType() ;
}
