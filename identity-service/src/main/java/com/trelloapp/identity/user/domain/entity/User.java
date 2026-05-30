package com.trelloapp.identity.user.domain.entity;

import java.time.OffsetDateTime;

import com.trelloapp.identity.auth.usecase.dto.GoogleLoginInputDTO;
import jakarta.persistence.*;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "auth_provider", nullable = false)
    private String authProvider;

    @Column(name = "avatar_url", nullable = false)
    private String avatarUrl;

    @Column(name = "current_refresh_token", nullable = false)
    private String currentRefreshToken;

    @Column(name = "last_login_at")
    private OffsetDateTime lastLoginAt;

    @Column(
            name = "created_at",
            nullable = false,
            insertable = false,
            updatable = false
    )
    private OffsetDateTime createdAt;

    @Column(
            name = "updated_at",
            nullable = false,
            insertable = false,
            updatable = false
    )
    private OffsetDateTime updatedAt;
    private static final String GOOGLE_AUTH_PROVIDER = "google";
    public static User createUserFromGoogle(
            GoogleLoginInputDTO inputDTO
    ) {
        User user = new User();
        user.setAuthProvider(GOOGLE_AUTH_PROVIDER);
        user.setEmail(inputDTO.email());
        user.setFirstName(inputDTO.firstName());
        user.setLastName(inputDTO.lastName());
        user.setLastLoginAt(OffsetDateTime.now());
        return  user;
    }
}