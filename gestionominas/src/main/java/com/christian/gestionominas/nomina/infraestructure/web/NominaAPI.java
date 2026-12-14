package com.christian.gestionominas.nomina.infraestructure.web;

import com.christian.gestionominas.nomina.domain.Nomina;
import com.christian.gestionominas.nomina.domain.NominaService;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/nominas")
public class NominaAPI {

    private final NominaService nomSer;

    public NominaAPI(NominaService nomSer) {
        this.nomSer = nomSer;
    }

    @PostMapping("/empleado/{dni}/filtrar")
    public Nomina obtenerNominaEmpleado(@PathVariable("dni") String DNI){
        Nomina nomina = nomSer.obtenerNominaPorEmpleadoDNI(DNI);
        System.out.println("ESTO ES EL CONTROLLER DE NOMINA");
        System.out.println(nomina.toString());
        return nomina;
    }
}
