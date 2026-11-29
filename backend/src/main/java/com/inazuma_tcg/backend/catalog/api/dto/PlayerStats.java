package com.inazuma_tcg.backend.catalog.api.dto;

public record PlayerStats(
    Integer kick,
    Integer body,
    Integer control,
    Integer guard,
    Integer stamina,
    Integer guts
) {
}
