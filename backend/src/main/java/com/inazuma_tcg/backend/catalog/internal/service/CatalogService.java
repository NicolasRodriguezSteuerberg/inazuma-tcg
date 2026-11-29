package com.inazuma_tcg.backend.catalog.internal.service;

import com.inazuma_tcg.backend.catalog.api.ICatalogApi;
import com.inazuma_tcg.backend.catalog.api.dto.HissatsuDTO;
import com.inazuma_tcg.backend.catalog.api.dto.PlayerDTO;
import com.inazuma_tcg.backend.catalog.internal.persistance.repository.HissatsuRepository;
import com.inazuma_tcg.backend.catalog.internal.persistance.repository.PlayerRepository;
import com.inazuma_tcg.backend.catalog.internal.service.mapper.HissatsuMapper;
import com.inazuma_tcg.backend.catalog.internal.service.mapper.PlayerMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CatalogService implements ICatalogApi {
    private final PlayerRepository playerRepository;
    private final HissatsuRepository hissatsuRepository;

    public CatalogService(PlayerRepository playerRepository, HissatsuRepository hissatsuRepository) {
        this.playerRepository = playerRepository;
        this.hissatsuRepository = hissatsuRepository;
    }

    @Override
    public List<PlayerDTO> getAllPlayers() {
        return playerRepository.findAll().stream()
                .map(PlayerMapper::toDto)
                .toList();
    }

    @Override
    public List<PlayerDTO> getPlayersByIds(List<String> playerIds) {
        return playerRepository.findAllById(playerIds).stream()
                .map(PlayerMapper::toDto)
                .toList();
    }

    @Override
    public List<HissatsuDTO> getAllHissatsus() {
        return hissatsuRepository.findAll().stream()
                .map(HissatsuMapper::toDto)
                .toList();
    }

    @Override
    public List<HissatsuDTO> getHissatsusByIds(List<String> hissatsusIds) {
        return hissatsuRepository.findAllById(hissatsusIds).stream()
                .map(HissatsuMapper::toDto)
                .toList();
    }
}
