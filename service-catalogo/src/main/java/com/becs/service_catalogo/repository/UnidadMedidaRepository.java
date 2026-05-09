package com.becs.service_catalogo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.becs.service_catalogo.model.UnidadMedida;
@Repository
public interface UnidadMedidaRepository extends JpaRepository<UnidadMedida, Long> 
{

}
