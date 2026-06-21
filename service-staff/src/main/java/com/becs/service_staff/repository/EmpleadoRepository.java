package com.becs.service_staff.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.becs.service_staff.model.Empleado;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {

    Optional<Empleado> findByRut(String rut);

    Optional<Empleado> findByMailIgnoreCase(String mail);

    boolean existsByRut(String rut);

    boolean existsByMailIgnoreCase(String mail);
}