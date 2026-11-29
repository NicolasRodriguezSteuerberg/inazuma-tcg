package com.inazuma_tcg.backend.catalog.internal.service.mapper;

import com.inazuma_tcg.backend.catalog.api.dto.PlayerDTO;
import com.inazuma_tcg.backend.catalog.api.dto.PlayerStatsDto;
import com.inazuma_tcg.backend.catalog.internal.persistance.entity.PlayerEntity;
import com.inazuma_tcg.backend.catalog.internal.persistance.entity.PlayerStats;

public class PlayerMapper {

    public static PlayerDTO toDto(PlayerEntity entity) {
        PlayerStats stats = entity.getStats();
        return new PlayerDTO(
                entity.getId(),
                entity.getName(),
                entity.getAffinity(),
                entity.getPosition(),
                new PlayerStatsDto(
                        stats.getKick(),
                        stats.getBody(),
                        stats.getControl(),
                        stats.getGuard(),
                        stats.getStamina(),
                        stats.getGuts()
                )
        );
    }
}
