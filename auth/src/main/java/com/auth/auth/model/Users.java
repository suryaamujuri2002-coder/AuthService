package com.auth.auth.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.OffsetDateTime;
import java.util.Set;

@Entity
@Table(name = "users")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "userid")
    private Long userid;

    @Column(name = "username", nullable = false)
    private String username;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    // NOTE: column name exactly "password_hashed" so data.sql matches
    @Column(name = "password_hash", nullable = false)
    private String password_hashed;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime created_at;

    // optional relation to roles (example)
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id", referencedColumnName = "userid"),
            inverseJoinColumns = @JoinColumn(name = "role_id", referencedColumnName = "roleid")
    )
    private Set<Roles> roles;
}
