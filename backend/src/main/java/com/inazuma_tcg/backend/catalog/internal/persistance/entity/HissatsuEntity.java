package com.inazuma_tcg.backend.catalog.internal.persistance.entity;

import com.inazuma_tcg.backend.catalog.api.enums.Affinity;
import com.inazuma_tcg.backend.catalog.api.enums.HissatsuType;
import jakarta.persistence.*;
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
@Entity(name = "Hissatsu")
@Table(name = "hissatsu")
public class HissatsuEntity {
    @Id
    private String id;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private HissatsuType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Affinity affinity;

    @Column(nullable = false)
    private Integer power;

    @CreationTimestamp
    private Instant createdAt;
    @UpdateTimestamp
    private Instant updatedAt;
}
