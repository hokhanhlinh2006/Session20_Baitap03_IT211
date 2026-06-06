package com.example.baitap03_ss20.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "user_tokens")
public class UserToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String refreshToken;

    private Boolean isRevoked;

    private Boolean isExpired;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private AppUser user;
}