package com.micro.Demo.persistence.entity;

import com.micro.Demo.enums.StatusEnum;
import jakarta.persistence.*;
import lombok.*;


import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 20, unique = true)
    private String username; // único para login

    @Column(nullable = false, length = 60)
    private String password;

    @Column(length = 50)
    private String email;

    private Integer edad;

    @Column(nullable = false)
    private Boolean disabled = false;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private StatusEnum status = StatusEnum.ACTIVE;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<UserRoleEntity> roles = new ArrayList<>();
}

