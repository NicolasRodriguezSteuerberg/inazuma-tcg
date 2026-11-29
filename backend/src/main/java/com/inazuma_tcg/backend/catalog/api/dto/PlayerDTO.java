package com.inazuma_tcg.backend.catalog.api.dto;

import com.inazuma_tcg.backend.catalog.api.enums.Affinity;
import com.inazuma_tcg.backend.catalog.api.enums.Position;

public record PlayerDTO(
    String id,
    String name,
    Affinity affinity,
    Position position,
    PlayerStatsDto stats
) {
}
