package com.christian.gestionominas.empleado.application;

import com.christian.gestionominas.empleado.domain.Empleado;
import com.christian.gestionominas.empleado.domain.EmpleadoRepository;
import com.christian.gestionominas.empleado.domain.EmpleadoService;
import com.christian.gestionominas.empleado.infrastructure.persistence.EmpleadoRepositoryImp;

import java.util.Iterator;
import java.util.List;

public class EmpleadoServiceImp implements EmpleadoService {

    /**
     * @param empRepo
     * @param nomRepo
     * @param ruta
     * @param rutaEmpleadosNuevos
     * @param rutaCopiaSeguridad
     */
    EmpleadoRepository empRepo = new EmpleadoRepositoryImp();
    NominaRepository nomRepo = new NominaRepositoryImp();
    String ruta = "src/main/resources/empleados.txt";
    String rutaEmpleadosNuevos = "src/main/resources/empleadosNuevos.txt";
    String rutaCopiaSeguridad = "src/main/resources/copiaSeguridad.txt";

    /**
     * Este metodo recoge la lista de empleado que le da EmpleadoRepository y la muestra por consola
     */
    @Override
    public void mostrarEmpleadosTxt() {
        List<Empleado> listaEmpleado = empRepo.obtenerEmpleadosTxt(ruta);
        Iterator iter = listaEmpleado.iterator();
        while (iter.hasNext()){
            Empleado emp = (Empleado) iter.next();
            emp.imprime();
        }
    }

    /**
     * Este metodo muestra todos los empleados de la base de datos por consola
     */
    @Override
    public void mostrarEmpleadosDB() {
        List<Empleado> listaEmpleado = empRepo.obtenerEmpleadoDB();
        for (Empleado elem:listaEmpleado){
            elem.imprime();
        }
    }

    /**
     * El siguiente metodo le envia a modifyEmployeeById los parametros que requiere para
     * modificar el empleado mediante Id
     * @param emp
     */
    @Override
    public void modificarEmpleadoPorId(Empleado emp) {
        empRepo.modifyEmployeeByDNITxt(emp, ruta);
    }

    /**
     * Este metodo actualiza un empleado ya existe en la base de datos.
     * @param emp
     * @return
     */
    @Override
    public boolean actualizarEmpleadoDB(Empleado emp) {
        return empRepo.modifyEmployeeByDNIDB(emp);
    }

    /**
     *
     * @param emp
     * @return
     */
    @Override
    public boolean altaEmpleado(Empleado emp) {
        boolean doneEmpleado = empRepo.insertEmployeeDB(emp);
        Nomina nomina = new Nomina();
        boolean doneNomina = nomRepo.insertNomina(nomina.sueldo(emp), emp.dni);
        if(doneEmpleado && doneNomina){
            return true;
        }else {
            return false;
        }
    }

    @Override
    public boolean altaEmpleado() {
        return empRepo.insertEmployeeFromTxtToDB(rutaEmpleadosNuevos);
    }

    @Override
    public Empleado obtenerEmpleadoPorDNI(String empleadoDNI) {
        return empRepo.obtenerEmpleadoByDNI(empleadoDNI);
    }

    @Override
    public Empleado obtenerEmpleado(Integer id) {
        return empRepo.obtenerEmpleadoById(id);
    }

    @Override
    public List<Empleado> obtenerEmpleadosDB() {
        return empRepo.obtenerEmpleadoDB();
    }

    @Override
    public List<Empleado> buscarEmpleadosFormulario(String nombre, String dni, String sexo, Integer categoria, Integer anyos) {
        return empRepo.obtenerEmpleadosBDFiltrados(nombre, dni, String.valueOf(sexo), categoria, anyos);
    }
}
