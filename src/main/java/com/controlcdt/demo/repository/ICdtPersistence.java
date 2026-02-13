package com.controlcdt.demo.repository;

import com.controlcdt.demo.entities.CdtEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ICdtPersistence extends JpaRepository<CdtEntity, Long> {

    public Optional<CdtEntity> findByNumeroOperacion(String numeroOperacion);
}
