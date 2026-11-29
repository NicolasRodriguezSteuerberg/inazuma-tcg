package com.inazuma_tcg.backend.catalog.internal.persistance.repository;

import com.inazuma_tcg.backend.catalog.internal.persistance.entity.PlayerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerRepository extends JpaRepository<PlayerEntity, String> {
}
