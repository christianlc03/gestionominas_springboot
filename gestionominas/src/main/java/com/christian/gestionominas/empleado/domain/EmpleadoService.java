package com.christian.gestionominas.empleado.domain;

import java.util.List;
import java.util.Optional;

public interface EmpleadoService {

    void mostrarEmpleadosDB();
    List<Empleado> obtenerEmpleadosDB();
    Empleado obtenerEmpleadoPorDNI(String empleadoDNI);
    Empleado obtenerEmpleadoPorID(Integer Id);
    Empleado actualizarEmpleadoDB(Empleado emp);
    Empleado altaEmpleado(Empleado emp);
}
