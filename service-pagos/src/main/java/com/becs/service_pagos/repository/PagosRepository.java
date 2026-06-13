package com.becs.service_pagos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.becs.service_pagos.model.Pagos;

@Repository
public interface PagosRepository extends JpaRepository<Pagos, Long>
{

}
