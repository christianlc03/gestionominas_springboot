package com.christian.gestionominas.nomina.application;

import com.christian.gestionominas.empleado.domain.Empleado;
import com.christian.gestionominas.empleado.domain.EmpleadoService;
import com.christian.gestionominas.nomina.domain.CalculadoraSueldo;
import com.christian.gestionominas.nomina.domain.Nomina;
import com.christian.gestionominas.nomina.domain.NominaRepository;
import com.christian.gestionominas.nomina.domain.NominaService;
import com.christian.gestionominas.nomina.infraestructure.persistence.NominaRepositoryImpl;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NominaServiceImpl implements NominaService {

    private final NominaRepository nominaRepository;
    private final EmpleadoService empleadoService;

    public NominaServiceImpl(NominaRepository nominaRepository, EmpleadoService empleadoService) {
        this.nominaRepository = nominaRepository;
        this.empleadoService = empleadoService;
    }

    @Override
    public void mostrarNominasDB() {
        List<Nomina> listaNominasDB = nominaRepository.obtenerNominasDB();
        for (Nomina nom : listaNominasDB){
            System.out.println(nom.toString());
        }
    }

    @Override
    public void mostrarNominaPorEmpleadoDB(String empleadoDNI) {
        Nomina nomina = nominaRepository.obtenerNominaPorEmpleadoDB(empleadoDNI);
        System.out.println(nomina);
    }

    @Override
    public Nomina obtenerNominaPorEmpleadoDNI(String empleadoDNI) {
        Empleado empleado = empleadoService.obtenerEmpleadoPorDNI(empleadoDNI);
        Nomina nomina = nominaRepository.obtenerNominaPorEmpleadoDB(empleadoDNI);
        nomina.setSueldo(CalculadoraSueldo.sueldo(empleado));
        return nomina;
    }

    @Override
    public Nomina insertarNominaDB(double sueldo, String empleadoDNI) {
        Nomina nomina = new Nomina();
        nomina.setEmpleado_dni(empleadoDNI);
        nomina.setSueldo(sueldo);
        return nominaRepository.insertNomina(nomina);
    }

    @Override
    public Nomina actualizarNominaByEmpleadoID(double sueldo, String empleadoDNI) {
        Nomina nomina = new Nomina();
        nomina.setEmpleado_dni(empleadoDNI);
        nomina.setSueldo(sueldo);
        return nominaRepository.insertNomina(nomina);
    }
}
