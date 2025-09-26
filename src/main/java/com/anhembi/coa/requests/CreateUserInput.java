package com.anhembi.coa.requests;

import com.anhembi.coa.entities.User;

public record CreateUserInput(String username, String fullname, String access) {

    public User toUser() {
        User user = new User();

        user.setUsername(username);
        user.setFullname(fullname);
        user.setAccess(access);
        user.setStatus("ATIVO");

        return user;
    }

}