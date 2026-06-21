package com.becs.service_usuarios_auth.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.becs.service_usuarios_auth.model.Rol;

public interface RolRepository extends JpaRepository<Rol, Long>
{
    Optional<Rol> findByNombreRol(String name);
}
