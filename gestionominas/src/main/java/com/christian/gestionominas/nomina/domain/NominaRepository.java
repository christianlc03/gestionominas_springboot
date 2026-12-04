package com.christian.gestionominas.nomina.domain;

import java.util.List;

public interface NominaRepository {
    List<Nomina> obtenerNominasDB();
    Nomina obtenerNominaPorEmpleadoDB(String empleadoDNI);
    boolean insertNomina(double sueldo, String empleadoDNI);
    boolean updateNominaByID(double sueldo, String empleadoDNI);
}
