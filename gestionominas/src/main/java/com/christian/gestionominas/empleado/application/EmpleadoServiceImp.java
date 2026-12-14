package com.christian.gestionominas.empleado.application;

import com.christian.gestionominas.empleado.domain.Empleado;
import com.christian.gestionominas.empleado.domain.EmpleadoRepository;
import com.christian.gestionominas.empleado.domain.EmpleadoService;
import org.springframework.stereotype.Service;

import java.util.Iterator;
import java.util.List;

@Service
public class EmpleadoServiceImp implements EmpleadoService {

    private final EmpleadoRepository empRepo;

    public EmpleadoServiceImp(EmpleadoRepository empRepo) {
        this.empRepo = empRepo;
    }

    /**
     * Este metodo muestra todos los empleados de la base de datos por consola
     */
    @Override
    public void mostrarEmpleadosDB() {
        List<Empleado> listaEmpleado = empRepo.obtenerEmpleadosDB();
        for (Empleado elem:listaEmpleado){
            elem.imprime();
        }
    }

    /**
     * Este metodo actualiza un empleado ya existe en la base de datos.
     * @param emp Empleado que quieres actualizar
     * @return
     */
    @Override
    public Empleado actualizarEmpleadoDB(Empleado emp) {
        return empRepo.saveEmployeeDB(emp);
    }

    /**
     * Este metodo da de alta un empleado, ACTUALMENTE NO SE USA
     * @param emp Empleado que quieres dar de alta
     * @return
     */
    @Override
    public Empleado altaEmpleado(Empleado emp) {
        return empRepo.saveEmployeeDB(emp);
    }

    /**
     * Este metodo obtiene un empleado buscandolo por su dni
     * @param empleadoDNI El dni por el que va a buscar el empleado
     * @return
     */
    @Override
    public Empleado obtenerEmpleadoPorDNI(String empleadoDNI) {
        return empRepo.obtenerEmpleadoByDNI(empleadoDNI);
    }

    /**
     * Este metodo obtiene un empleado buscandolo por un parametro de entrada
     * @param id El parametro de busqueda del empleado es su id.
     * @return
     */
    @Override
    public Empleado obtenerEmpleadoPorID(Integer id) {
        return empRepo.obtenerEmpleadoById(id);
    }

    /**
     * Es metodo devuelve una lista con todos los empleados de la base de datos
     * @return Lista de objetos empleados
     */
    @Override
    public List<Empleado> obtenerEmpleadosDB() {
        return empRepo.obtenerEmpleadosDB();
    }
}
