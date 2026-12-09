package com.christian.gestionominas.nomina.domain;

import java.util.List;


public interface NominaRepository {
    List<Nomina> obtenerNominasDB();
    Nomina obtenerNominaPorEmpleadoDB(String empleadoDNI);
    Nomina insertNomina(Nomina nomina);
}
