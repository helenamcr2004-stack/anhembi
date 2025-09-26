package com.anhembi.coa.requests;

import com.anhembi.coa.entities.User;
import com.anhembi.coa.entities.UserAccessEnum;

import java.util.Date;

public record ChangeUserAccessInput(String access) {

    public User toUser() {
        User user = new User();

        user.setAccess(access);
        user.setStatus("ATIVO");

        return user;
    }
}