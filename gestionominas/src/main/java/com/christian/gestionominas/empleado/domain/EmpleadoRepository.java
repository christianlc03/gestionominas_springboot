package com.christian.gestionominas.empleado.domain;

import java.util.List;

public interface EmpleadoRepository {

    /**
     * Metodo abstracto que devuelve una lista con todos los empleados de la base de datos
     * @return Lista de empleados
     */
    List<Empleado> obtenerEmpleadosDB();

    /**
     * Metodo abstracto que devuelve un empleado por su dni
     * @param empleadoDNI Parametro de busqueda del empleado
     * @return Devuelve un objeto empleado
     */
    Empleado obtenerEmpleadoByDNI(String empleadoDNI);

    /**
     * Metodo abstracto que devuelve un empleado por su id
     * @param id Parametro de busqueda del empleado
     * @return Devuelve un objeto empleado
     */
    Empleado obtenerEmpleadoById(Integer id);

    /**
     * Metodo abstracto que guarda / modifica un empleado en la base de datos, lo guarda si el objeto que envia por parametro
     * no tiene id, y lo modifica en la base de datos si el empleado que envia si tiene id
     * @param emp Objeto empleado que quieres guardar / modificar
     * @return Devuelve el objeto con id si antes no lo tenia si lo esta guardando y devuelve el objeto modificado si lo que quieres es modificarlo.
     */
    Empleado saveEmployeeDB(Empleado emp);
}
