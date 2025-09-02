package com.micro.Demo.persistence.entity;


import jakarta.persistence.*;
import lombok.*;


import java.time.LocalDateTime;


@Entity
@Table(name = "user_role")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserRoleEntity {


@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


@Column(nullable = false, length = 50)
private String role; // guardar siempre con prefijo ROLE_ (normalizado en servicio)


@Column(name = "granted_date", nullable = false)
private LocalDateTime grantedDate;


@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "user_id", nullable = false)
private UserEntity user;


public UserRoleEntity(String role, LocalDateTime grantedDate, UserEntity user) {
this.role = role;
this.grantedDate = grantedDate;
this.user = user;
}
}
