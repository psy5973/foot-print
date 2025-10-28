package com.studev.account.request;

import com.studev.user.entities.User;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class AccountRequest {
    private String email;
    private String password;
    private String passwordConfirm;
    private LocalDate birthDt;
    private String userName;

    public User toEntity() {
        User user = new User();
        user.setEmail(this.email);
        user.setPassword(this.password);
        user.setUserName(this.userName);
        user.setBirthDt(this.birthDt);

        return user;
    }

    @Override
    public String toString() {
        return "AccountRequest{" +
                "email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", passwordConfirm='" + passwordConfirm + '\'' +
                ", birthDt=" + birthDt +
                ", userName='" + userName + '\'' +
                '}';
    }
}
