package com.claudistack.blog.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Entity
@Table(name = "profiles")
@ToString
public class Profile {
    @Id
    @Column(name = "user_id")
    private Long id;

    @Column(name = "city")
    private String city;

    @Column(name = "phone")
    private String phone;
    @MapsId
    @OneToOne(cascade = CascadeType.REMOVE)
    @JoinColumn(name = "user_id")
    @ToString.Exclude
    private User user;

}