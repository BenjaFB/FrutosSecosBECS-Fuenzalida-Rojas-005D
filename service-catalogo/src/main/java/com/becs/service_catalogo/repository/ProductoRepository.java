package com.becs.service_catalogo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.becs.service_catalogo.model.Producto;
@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> 
{

}
