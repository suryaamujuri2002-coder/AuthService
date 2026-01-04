package com.auth.auth.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "roles")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Roles {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "roleid")            // optional: use roleid if you like; Hibernate will create it
    private Long id;

    @Column(name = "name", nullable = false, unique = true)
    private String name;
}