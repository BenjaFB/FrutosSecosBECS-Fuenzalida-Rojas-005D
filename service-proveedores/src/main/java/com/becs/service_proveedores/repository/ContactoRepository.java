package com.becs.service_proveedores.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.becs.service_proveedores.model.Contacto;


@Repository
public interface ContactoRepository extends JpaRepository<Contacto, Long>
{
    
}
