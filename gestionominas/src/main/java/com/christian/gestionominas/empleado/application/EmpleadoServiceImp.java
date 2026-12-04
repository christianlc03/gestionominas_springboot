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
        List<Empleado> listaEmpleado = empRepo.obtenerEmpleadoDB();
        for (Empleado elem:listaEmpleado){
            elem.imprime();
        }
    }

    /**
     * Este metodo actualiza un empleado ya existe en la base de datos.
     * @param emp
     * @return
     */
    @Override
    public Empleado actualizarEmpleadoDB(Empleado emp) {
        return empRepo.saveEmployeeByDNIDB(emp);
    }

    /**
     *
     * @param emp
     * @return
     */
    @Override
    public Empleado altaEmpleado(Empleado emp) {
        return empRepo.saveEmployeeByDNIDB(emp);
    }

    @Override
    public Empleado obtenerEmpleadoPorDNI(String empleadoDNI) {
        return empRepo.obtenerEmpleadoByDNI(empleadoDNI);
    }

    @Override
    public Empleado obtenerEmpleadoPorID(Integer id) {
        return empRepo.obtenerEmpleadoById(id);
    }

    @Override
    public List<Empleado> obtenerEmpleadosDB() {
        return empRepo.obtenerEmpleadoDB();
    }
}
