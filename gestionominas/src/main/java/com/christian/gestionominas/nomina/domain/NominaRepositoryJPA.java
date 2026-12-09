package com.christian.gestionominas.nomina.domain;

import com.christian.gestionominas.nomina.infraestructure.persistence.NominaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface NominaRepositoryJPA extends JpaRepository<NominaEntity, Integer> {
    Optional<Nomina> findByEmpleadoEntity(String empleadoDNI);
}
