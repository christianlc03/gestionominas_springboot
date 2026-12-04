package com.christian.gestionominas.nomina.domain;

import java.util.Optional;

public interface NominaService {
    void mostrarNominasDB();
    void mostrarNominaPorEmpleadoDB(String empleadoDNI);
    Nomina obtenerNominaPorEmpleadoDNI(String empleadoDNI);
    boolean insertarNominaDB(double sueldo, String empleadoDNI);
    boolean actualizarNominaByEmpleadoID(double sueldo, String empleadoDNI);
    Optional<Nomina> obtenerOCrearNomina(String dni);
}
