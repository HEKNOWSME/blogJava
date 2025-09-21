package com.claudistack.blog.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "users")
@ToString
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "email")
    private String email;

    @Column(name = "password")
    private String password;

    @OneToMany(mappedBy = "user")
    @ToString.Exclude
    private Set<Post> posts = new LinkedHashSet<>();

    @OneToOne(mappedBy = "user", cascade = CascadeType.MERGE)
    @ToString.Exclude
    private Profile profile;

}