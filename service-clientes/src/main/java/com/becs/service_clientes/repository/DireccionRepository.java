package com.becs.service_clientes.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.becs.service_clientes.model.Direccion;

@Repository
public interface DireccionRepository extends JpaRepository<Direccion, Long>
{
    Optional<Direccion> findByDireccionIgnoreCaseAndComunaIgnoreCaseAndRegionIgnoreCase(String direccion, String comuna, String region);
}
