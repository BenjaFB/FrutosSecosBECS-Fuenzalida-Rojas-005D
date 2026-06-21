package com.becs.service_inventario.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.becs.service_inventario.model.StockProducto;

@Repository
public interface StockProductoRepository extends JpaRepository<StockProducto, Long>
{

}
