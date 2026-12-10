package com.christian.gestionominas.nomina.infraestructure.persistence;

import com.christian.gestionominas.empleado.domain.EmpleadoRepository;
import com.christian.gestionominas.empleado.infrastructure.persistence.EmpleadoEntity;
import com.christian.gestionominas.nomina.domain.Nomina;
import com.christian.gestionominas.nomina.domain.NominaRepository;
import com.christian.gestionominas.nomina.domain.NominaRepositoryJPA;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;

@Primary
@Repository
public class NominaRepositoryImplJPA implements NominaRepository{

    private final NominaRepositoryJPA nominaRepositoryJPA;
    private final EmpleadoRepository empleadoRepository;
    private final NominaMapper nominaMapper;

    public NominaRepositoryImplJPA(NominaRepositoryJPA nominaRepositoryJPA, EmpleadoRepository empleadoRepository, NominaMapper nominaMapper) {
        this.nominaRepositoryJPA = nominaRepositoryJPA;
        this.empleadoRepository = empleadoRepository;
        this.nominaMapper = nominaMapper;
    }

    @Override
    public List<Nomina> obtenerNominasDB() {
        return nominaRepositoryJPA.findAll().stream().map(nominaMapper::toDomain).toList();
    }

    @Override
    public Nomina obtenerNominaPorEmpleadoDB(String empleadoDNI) {
        return nominaRepositoryJPA.findByEmpleadoEntity(empleadoDNI).get();
    }

    @Override
    public Nomina insertNomina(Nomina nomina) {
        NominaEntity nominaEntity = nominaMapper.toEntity(nomina);
        return nominaMapper.toDomain(nominaRepositoryJPA.save(nominaEntity));
    }
}
