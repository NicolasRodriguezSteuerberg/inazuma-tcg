package com.inazuma_tcg.backend.catalog.internal.presentation.controller;

import com.inazuma_tcg.backend.catalog.api.dto.HissatsuDTO;
import com.inazuma_tcg.backend.catalog.internal.service.CatalogService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("hissatsu")
public class HissatsuController {
    private final CatalogService catalogService;

    public HissatsuController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    private List<HissatsuDTO> getHissatsus(
            @RequestParam(required = false)
            List<String> ids
    ) {
        if (ids != null && !ids.isEmpty()) {
            return catalogService.getHissatsusByIds(ids);
        }
        return catalogService.getAllHissatsus();
    }
}
