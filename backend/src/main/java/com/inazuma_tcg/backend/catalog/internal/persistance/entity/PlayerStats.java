package com.inazuma_tcg.backend.catalog.internal.persistance.entity;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Embeddable
public class PlayerStats {
    @NotNull()
    @Min(1)
    private Integer kick;
    @NotNull()
    @Min(1)
    private Integer body;
    @NotNull()
    @Min(1)
    private Integer control;
    @NotNull()
    @Min(1)
    private Integer guard;
    @NotNull()
    @Min(1)
    private Integer stamina;
    @NotNull()
    @Min(1)
    private Integer guts;
}
