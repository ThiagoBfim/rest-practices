package com.bomfim.api.mapper;

import com.bomfim.api.controller.dto.Contact;
import com.bomfim.api.controller.dto.EmailContact;
import com.bomfim.api.controller.dto.PhoneContact;
import com.bomfim.api.controller.dto.UserResponse;
import com.bomfim.api.domain.ContactEntity;
import com.bomfim.api.domain.EmailContactEntity;
import com.bomfim.api.domain.PhoneContactEntity;
import com.bomfim.api.domain.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.SubclassMapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    List<UserResponse> toUsers(List<UserEntity> users);

    @SubclassMapping(target = EmailContact.class, source = EmailContactEntity.class)
    @SubclassMapping(target = PhoneContact.class, source = PhoneContactEntity.class)
    Contact contactEntityToContact(ContactEntity contactEntity);

//    default Contact contactEntityToContact(ContactEntity contactEntity) {
//        return switch (contactEntity) {
//            case EmailContactEntity emailContact -> new EmailContact().email(emailContact.getEmail());
//            case PhoneContactEntity phoneContact -> new PhoneContact().phoneNumber(phoneContact.getPhoneNumber());
//        };
//    }

//    default Contact contactEntityToContact(ContactEntity contactEntity) {
//        if (contactEntity instanceof EmailContactEntity emailContact) {
//            return new EmailContact().email(emailContact.getEmail());
//        }
//        if (contactEntity instanceof PhoneContactEntity phoneContact) {
//            return new PhoneContact().phoneNumber(phoneContact.getPhoneNumber());
//        }
//        return null;
//    }
}
