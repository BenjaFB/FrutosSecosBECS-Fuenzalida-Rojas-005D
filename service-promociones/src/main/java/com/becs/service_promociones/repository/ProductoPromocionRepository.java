package com.becs.service_promociones.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.becs.service_promociones.model.ProductoPromocion;

@Repository
public interface ProductoPromocionRepository extends JpaRepository<ProductoPromocion, Long>
{

}
