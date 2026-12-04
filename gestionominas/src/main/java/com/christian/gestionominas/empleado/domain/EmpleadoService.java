package com.christian.gestionominas.empleado.domain;

import java.util.List;
import java.util.Optional;

public interface EmpleadoService {

    void mostrarEmpleadosTxt();
    void mostrarEmpleadosDB();
    List<Empleado> obtenerEmpleadosDB();
    void modificarEmpleadoPorId(Empleado emp);
    Empleado obtenerEmpleadoPorDNI(String empleadoDNI);
    Empleado obtenerEmpleado(Integer Id);
    boolean actualizarEmpleadoDB(Empleado emp);
    boolean altaEmpleado(Empleado emp);
    boolean altaEmpleado();
    List<Empleado> buscarEmpleadosFormulario(String nombre, String dni, String sexo, Integer categoria, Integer anyos);

}
