package org.fernandodev.model;


import jakarta.persistence.*;
import lombok.*;
import org.fernandodev.model.enums.UserRole;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    @Column(name = "username", unique = true, nullable = false, length = 50)
    private String username;

    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false, length = 20)
    private UserRole role = UserRole.CAJERO;

    @Column(name = "active", nullable = false)
    private Boolean active = true;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "paternalLastName", nullable = false, length = 100)
    private String paternalLastName;

    @Column(name = "maternalLastName", nullable = false, length = 100)
    private String maternalLastName;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "last_login")
    private LocalDateTime lastLogin;


    // metodos utiles
    @PrePersist
    public void prePersist() {
        if (this.active == null) {
            this.active = true;
        }
    }
}
