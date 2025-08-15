package com.footprint.domain.user.entities;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
public class User {
    @Id
    @GeneratedValue
    private Long userSeq;
    private String email;
    private String password;
    private String userName;
    private LocalDate birthDt;
}
