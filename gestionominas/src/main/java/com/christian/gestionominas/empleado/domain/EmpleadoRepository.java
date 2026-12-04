package com.christian.gestionominas.empleado.domain;

import java.util.List;

public interface EmpleadoRepository {

    List<Empleado> obtenerEmpleadoDB();
    Empleado obtenerEmpleadoByDNI(String empleadoDNI);
    Empleado obtenerEmpleadoById(Integer id);
    Empleado saveEmployeeByDNIDB(Empleado emp);
}
