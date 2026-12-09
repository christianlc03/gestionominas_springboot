package com.christian.gestionominas.empleado.domain;

import java.util.List;

public interface EmpleadoRepository {

    List<Empleado> obtenerEmpleadosDB();
    Empleado obtenerEmpleadoByDNI(String empleadoDNI);
    Empleado obtenerEmpleadoById(Integer id);
    Empleado saveEmployeeDB(Empleado emp);
}
