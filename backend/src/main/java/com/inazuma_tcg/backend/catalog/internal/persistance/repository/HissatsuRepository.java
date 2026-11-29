package com.inazuma_tcg.backend.catalog.internal.persistance.repository;

import com.inazuma_tcg.backend.catalog.internal.persistance.entity.HissatsuEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HissatsuRepository extends JpaRepository<HissatsuEntity, String> {

}
