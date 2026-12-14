package com.christian.gestionominas.empleado.infrastructure.web;

import com.christian.gestionominas.empleado.domain.Empleado;
import com.christian.gestionominas.empleado.domain.EmpleadoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoAPI {

    private final EmpleadoService empSer;

    public EmpleadoAPI(EmpleadoService empSer){
        this.empSer = empSer;
    }

    @GetMapping("/listar")
    public List<Empleado> listar(){
        return empSer.obtenerEmpleadosDB();
    }

    @PostMapping("/{dni}/buscar")
    public Empleado empleado(@PathVariable String dni){
        return empSer.obtenerEmpleadoPorDNI(dni);
    }

    @PostMapping("/{id}/modificar")
    public Empleado modificarEmpleado(@PathVariable Integer id, @ModelAttribute Empleado empleado){
        empleado.setId(id);
        return empSer.actualizarEmpleadoDB(empleado);
    }
}
