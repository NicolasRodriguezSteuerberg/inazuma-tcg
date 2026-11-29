package com.inazuma_tcg.backend.catalog.internal.service;

import com.inazuma_tcg.backend.catalog.api.ICatalogApi;
import com.inazuma_tcg.backend.catalog.api.dto.HissatsuDTO;
import com.inazuma_tcg.backend.catalog.api.dto.PlayerDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CatalogService implements ICatalogApi {
    @Override
    public List<PlayerDTO> getAllPlayers() {
        return List.of();
    }

    @Override
    public List<PlayerDTO> getPlayersByIds(List<Long> playerIds) {
        return List.of();
    }

    @Override
    public List<HissatsuDTO> getAllHissatsus() {
        return List.of();
    }

    @Override
    public List<HissatsuDTO> getHissatsusByIds(List<Long> hissatsusIds) {
        return List.of();
    }
}
