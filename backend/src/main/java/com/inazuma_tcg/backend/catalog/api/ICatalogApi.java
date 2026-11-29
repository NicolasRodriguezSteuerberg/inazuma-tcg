package com.inazuma_tcg.backend.catalog.api;

import com.inazuma_tcg.backend.catalog.api.dto.HissatsuDTO;
import com.inazuma_tcg.backend.catalog.api.dto.PlayerDTO;

import java.util.List;

public interface ICatalogApi {
    List<PlayerDTO> getAllPlayers();
    List<PlayerDTO> getPlayersByIds(List<String> playerIds);

    List<HissatsuDTO> getAllHissatsus();
    List<HissatsuDTO> getHissatsusByIds(List<String> hissatsusIds);
}
