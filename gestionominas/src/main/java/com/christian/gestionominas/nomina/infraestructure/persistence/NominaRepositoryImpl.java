package com.christian.gestionominas.nomina.infraestructure.persistence;

import com.christian.gestionominas.nomina.domain.Nomina;
import com.christian.gestionominas.nomina.domain.NominaRepository;

import java.util.List;

public class NominaRepositoryImpl implements NominaRepository {
    @Override
    public List<Nomina> obtenerNominasDB() {
        return List.of();
    }

    @Override
    public Nomina obtenerNominaPorEmpleadoDB(String empleadoDNI) {
        return null;
    }

    @Override
    public boolean insertNomina(double sueldo, String empleadoDNI) {
        return false;
    }

    @Override
    public boolean updateNominaByID(double sueldo, String empleadoDNI) {
        return false;
    }
}
