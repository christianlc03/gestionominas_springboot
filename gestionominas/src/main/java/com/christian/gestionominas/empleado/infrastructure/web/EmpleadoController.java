package com.christian.gestionominas.empleado.infrastructure.web;

import com.christian.gestionominas.empleado.application.EmpleadoServiceImp;
import com.christian.gestionominas.empleado.domain.Empleado;
import com.christian.gestionominas.empleado.domain.EmpleadoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EmpleadoController {

    EmpleadoService empSer = new EmpleadoServiceImp();
    NominaService nomSer = new NominaServiceImp();

    public EmpleadoController(){

    }

    @GetMapping("/")
    public String inicio(){
        System.out.println("Estoy intentando acceder a index");
        return "index";
    }

    @GetMapping("/empleados")
    public String listar(Model model){
        model.addAttribute("empleados", empSer.obtenerEmpleadosDB());
        return "empleados";
    }

    @GetMapping("/empleado/filtrar")
    public String formulario(){
        return "formulario";
    }

    @PostMapping("/empleado/filtrar")
    public String obtenerNominaEmpleado(Model model, @RequestParam("dni_empleado") String DNI){
        Empleado empleado = empSer.obtenerEmpleadoPorDNI(DNI);
        Nomina nomina = new Nomina();
        Nomina empleadoNomina = nomSer.obtenerNominaPorEmpleadoDNI(DNI);
        if(empleado != null){
            if(empleadoNomina.getEmpleado_dni() == null){
                empleadoNomina.setEmpleado_dni(DNI);
                empleadoNomina.setSueldo(nomina.sueldo(empleado));
                nomSer.insertarNominaDB(empleadoNomina.getSueldo(), empleadoNomina.getEmpleado_dni());
            }
            model.addAttribute("nomina",empleadoNomina);
        }else{
            model.addAttribute("error","No se encontro el empleado o su nomina");
        }
        return "salarioEmpleado";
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
