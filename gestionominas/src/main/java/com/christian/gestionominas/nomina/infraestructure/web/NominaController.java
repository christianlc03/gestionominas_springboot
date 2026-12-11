package com.christian.gestionominas.nomina.infraestructure.web;

import com.christian.gestionominas.empleado.domain.Empleado;
import com.christian.gestionominas.nomina.domain.CalculadoraSueldo;
import com.christian.gestionominas.nomina.domain.Nomina;
import com.christian.gestionominas.nomina.domain.NominaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class NominaController {

    private final NominaService nomSer;

    public NominaController(NominaService nomSer) {
        this.nomSer = nomSer;
    }

    @PostMapping("/empleado/filtrar")
    public String obtenerNominaEmpleado(Model model, @RequestParam("dni_empleado") String DNI){
        Nomina nomina = nomSer.obtenerNominaPorEmpleadoDNI(DNI);
        System.out.println("ESTO ES EL CONTROLLER DE NOMINA");
        System.out.println(nomina.toString());
        model.addAttribute("nomina", nomina);
        return "salarioEmpleado";
    }
}
