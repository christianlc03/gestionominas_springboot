package com.christian.gestionominas.nomina.domain;

import java.util.Optional;

public interface NominaService {
    void mostrarNominasDB();
    void mostrarNominaPorEmpleadoDB(String empleadoDNI);
    Nomina obtenerNominaPorEmpleadoDNI(String empleadoDNI);
    Nomina insertarNominaDB(double sueldo, String empleadoDNI);
    Nomina actualizarNominaByEmpleadoID(double sueldo, String empleadoDNI);
}
