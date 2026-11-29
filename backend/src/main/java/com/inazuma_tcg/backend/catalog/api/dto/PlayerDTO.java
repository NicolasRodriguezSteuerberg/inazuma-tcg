package com.inazuma_tcg.backend.catalog.api.dto;

import com.inazuma_tcg.backend.catalog.api.enums.Affinity;

public record PlayerDTO(
    String name,
    String slug,
    Affinity affinity,
    PlayerStats stats
) {
}
