package com.inazuma_tcg.backend.catalog.internal.persistance.entity;

import com.inazuma_tcg.backend.catalog.api.enums.Affinity;
import com.inazuma_tcg.backend.catalog.api.enums.Position;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity(name = "Player")
@Table(name = "player")
public class PlayerEntity {
    @Id
    private String id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Affinity affinity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Position position;

    @Valid
    @Embedded
    private PlayerStats stats;

    @CreationTimestamp
    private Instant createdAt;
    @UpdateTimestamp
    private Instant updatedAt;
}