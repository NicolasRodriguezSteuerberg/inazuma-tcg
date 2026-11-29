package com.inazuma_tcg.backend.catalog.api.dto;

import com.inazuma_tcg.backend.catalog.api.enums.Affinity;
import com.inazuma_tcg.backend.catalog.api.enums.HissatsuType;

public record HissatsuDTO(
        String id,
        String name,
        HissatsuType type,
        Affinity affinity,
        Integer power
) {
}
