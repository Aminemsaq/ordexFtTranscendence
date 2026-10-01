package com.ordex.backend.common.entity;

import jakarta.persistence.*;

import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.ordex.backend.common.enums.UserRole;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "password_hash")
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role;

    @Column(nullable = false)
    @ColumnDefault("true")
    private boolean enabled = true;

    @Column(name = "requires_pin", nullable = false)
    @ColumnDefault("false")
    private boolean requiresPin = false;

    @Column(name = "pin_hash")
    private String pinHash;

    @Column(name = "failed_pin_attempts", nullable = false)
    @ColumnDefault("0")
    private int failedPinAttempts = 0;

    @Column(name = "pin_locked", nullable = false)
    @ColumnDefault("false")
    private boolean pinLocked = false;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public UserRole getRole() {
        return role;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public boolean isRequiresPin() {
        return requiresPin;
    }

    public String getPinHash() {
        return pinHash;
    }

    public int getFailedPinAttempts() {
        return failedPinAttempts;
    }

    public boolean isPinLocked() {
        return pinLocked;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void setRequiresPin(boolean requiresPin) {
        this.requiresPin = requiresPin;
    }

    public void setPinHash(String pinHash) {
        this.pinHash = pinHash;
    }

    public void setFailedPinAttempts(int failedPinAttempts) {
        this.failedPinAttempts = failedPinAttempts;
    }

    public boolean isOnboarded() {
        return this.passwordHash != null;
    }

    public void setPinLocked(boolean pinLocked) {
        this.pinLocked = pinLocked;
    }


}