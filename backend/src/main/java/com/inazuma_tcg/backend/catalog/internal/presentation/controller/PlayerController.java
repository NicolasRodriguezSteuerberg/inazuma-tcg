package com.inazuma_tcg.backend.catalog.internal.presentation.controller;

import com.inazuma_tcg.backend.catalog.api.dto.PlayerDTO;
import com.inazuma_tcg.backend.catalog.internal.service.CatalogService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("player")
public class PlayerController {
    private final CatalogService catalogService;

    public PlayerController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<PlayerDTO> findPlayers(
            @RequestParam(required = false)
            List<String> ids
    ) {
        if (ids != null && !ids.isEmpty()) {
            return catalogService.getPlayersByIds(ids);
        }

        return catalogService.getAllPlayers();
    }
}
