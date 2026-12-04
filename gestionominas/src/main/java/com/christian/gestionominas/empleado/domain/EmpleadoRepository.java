package com.christian.gestionominas.empleado.domain;

import java.util.List;

public interface EmpleadoRepository {

    List<Empleado> obtenerEmpleadosTxt(String ruta);
    List<Empleado> obtenerEmpleadoDB();
    Empleado obtenerEmpleadoByDNI(String empleadoDNI);
    Empleado obtenerEmpleadoById(Integer id);
    void modifyEmployeeByDNITxt(Empleado emp, String ruta);
    Empleado modifyEmployeeByDNIDB(Empleado emp);
    boolean insertEmployeeDB(Empleado emp);
    boolean insertEmployeeFromTxtToDB(String ruta);
    //El de abajo no se usa todavia
    List<Empleado> obtenerEmpleadosBDFiltrados(String nombre, String dni, String sexo, Integer categoria, Integer anyos);
}
