package com.inazuma_tcg.backend.catalog.internal.service.mapper;

import com.inazuma_tcg.backend.catalog.api.dto.HissatsuDTO;
import com.inazuma_tcg.backend.catalog.internal.persistance.entity.HissatsuEntity;

public class HissatsuMapper {
    public static HissatsuDTO toDto(HissatsuEntity entity) {
        return new HissatsuDTO(
                entity.getId(),
                entity.getName(),
                entity.getType(),
                entity.getAffinity(),
                entity.getPower()
        );
    }
}
