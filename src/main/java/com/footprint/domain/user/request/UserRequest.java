package com.footprint.domain.user.request;

import com.footprint.domain.user.entities.User;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class UserRequest {
    private String email;
    private String password;
    private String passwordConfirm;
    private LocalDate birthDt;
    private String userName;

    public User toEntity() {
        User user = new User();

        return user;
    }
}
