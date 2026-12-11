package com.christian.gestionominas.empleado.infrastructure.web;

import com.christian.gestionominas.empleado.application.EmpleadoServiceImp;
import com.christian.gestionominas.empleado.domain.Empleado;
import com.christian.gestionominas.empleado.domain.EmpleadoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EmpleadoController {

    private final EmpleadoService empSer;

    public EmpleadoController(EmpleadoService empSer){
        this.empSer = empSer;
    }

    @GetMapping("/")
    public String inicio(){
        System.out.println("Estoy intentando acceder a index");
        return "index";
    }

    @GetMapping("/empleados")
    public String listar(Model model){
        model.addAttribute("empleados", empSer.obtenerEmpleadosDB());
        empSer.mostrarEmpleadosDB();
        return "empleados";
    }

    @GetMapping("/empleado/filtrar")
    public String formulario(){
        return "formulario";
    }

    @GetMapping("/empleado/editar")
    public String empleadoEditar(){
        return "empleadoEditar";
    }

    @PostMapping("/empleado/buscar")
    public String empleado(Model model, @RequestParam("dni_empleado") String dni){
        Empleado empleado = empSer.obtenerEmpleadoPorDNI(dni);
        model.addAttribute("empleado",empleado);
        return "empleadoEditar";
    }

    @PostMapping("/empleado/{id}/modificar")
    public String modificarEmpleado(@PathVariable Integer id, @ModelAttribute Empleado empleado){
        empleado.setId(id);
        empSer.actualizarEmpleadoDB(empleado);
        return "empleadoEditar";
    }

}
