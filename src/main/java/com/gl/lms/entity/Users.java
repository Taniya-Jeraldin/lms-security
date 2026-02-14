package com.gl.lms.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "userData")
@Setter
@Getter
@NoArgsConstructor
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name="name",nullable = false, unique = true)
    private String name;

    @Column(name="email",nullable = false, unique = true)
    private String email;

    // Password for authentication
    @Column(name = "password", nullable = false)
    private String password;

    // Role for authorization (ADMIN / USER)
    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false)
    private Role role;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "library_cards_id", nullable = false)
    private LibraryCards libraryCards;


}
