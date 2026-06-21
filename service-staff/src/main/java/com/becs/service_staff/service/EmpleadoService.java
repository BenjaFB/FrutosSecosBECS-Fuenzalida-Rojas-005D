package com.becs.service_staff.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.becs.service_staff.model.Cargo;
import com.becs.service_staff.model.Empleado;
import com.becs.service_staff.repository.CargoRepository;
import com.becs.service_staff.repository.EmpleadoRepository;



@Service
public class EmpleadoService {
    @Autowired
    private  EmpleadoRepository empleadoRepository;
    @Autowired
    private  CargoRepository cargoRepository;

    // METODOS DE EMPLEADO
    public List<Empleado> listarEmpleados() 
    {
        return empleadoRepository.findAll();
    }

    public Optional<Empleado> buscarEmpleadoPorId(Long id) 
    {
        return empleadoRepository.findById(id);
    }

    @Transactional
    public Empleado guardarEmpleado(Empleado empleado) 
    {
        if (empleado.getCargo() == null) 
    {
        throw new RuntimeException("El empleado debe tener un cargo asociado");
    }
    Cargo cargoRecibido = empleado.getCargo();
    Cargo cargoFinal;

    // Si trae ID, se busca el cargo existente
    if (cargoRecibido.getId() != null) 
        {
        cargoFinal = cargoRepository
                .findById(cargoRecibido.getId())
                .orElseThrow(() -> new RuntimeException("No existe un cargo con el ID indicado"));
    } 
    else 
        {
        // Si no trae ID, debe traer nombre
        if (cargoRecibido.getNombre() == null || cargoRecibido.getNombre().isBlank()) 
        {
            throw new RuntimeException("El cargo debe incluir un ID o un nombre");
        }

        /*
         * Busca el cargo por nombre.
         * Si existe, lo reutiliza.
         * Si no existe, lo crea.
         */
        cargoFinal = cargoRepository.findByNombreIgnoreCase(cargoRecibido.getNombre().trim()).orElseGet(() -> 
                {
                    if (cargoRecibido.getActivo() == null) 
                    {
                        cargoRecibido.setActivo(true);
                    }
                    return cargoRepository.save(cargoRecibido);
                });
    }
        empleado.setCargo(cargoFinal);  
        return empleadoRepository.save(empleado);
    }

    @Transactional
    public void eliminarEmpleado(Long id) 
    {
        Empleado existente = empleadoRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Empleado no encontrado"));
        empleadoRepository.delete(existente);
    }

    // MÉTODOS DE CARGO
    public List<Cargo> listarCargos() 
    {
        return cargoRepository.findAll();
    }

    public Optional<Cargo> buscarCargoPorId(Long id) 
    {
        return cargoRepository.findById(id);
    }

    @Transactional
    public Cargo guardarCargo(Cargo cargo) 
    {

        if (cargo.getActivo() == null) 
        {
            cargo.setActivo(true);
        }

        return cargoRepository.save(cargo);
    }

    @Transactional
    public void eliminarCargo(Long id) 
    {
        Cargo existente = cargoRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Cargo no encontrado"));

        cargoRepository.delete(existente);
    }

}
