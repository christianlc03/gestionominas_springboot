package com.christian.gestionominas.nomina.domain;

import com.christian.gestionominas.empleado.domain.Empleado;

/**
 * Clase que define una nomina
 */
public class Nomina {

    private int nomina_id;
    private double sueldo;
    private String empleado_dni;

    public Nomina(){};

    public Nomina(int nomina_id, double sueldo, String empleado_dni) {
        this.nomina_id = nomina_id;
        this.sueldo = sueldo;
        this.empleado_dni = empleado_dni;
    }

    public int getNomina_id() {
        return nomina_id;
    }

    public void setNomina_id(int nomina_id) {
        this.nomina_id = nomina_id;
    }

    public String getEmpleado_dni() {
        return empleado_dni;
    }

    public void setEmpleado_dni(String empleado_dni) {
        this.empleado_dni = empleado_dni;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    public void imprime(){
        System.out.println("---- El empleado: " + empleado_dni);
        System.out.println("---- Cobra: " + sueldo + " €");
        System.out.println("------------");
    }

    @Override
    public String toString() {
        return "Nomina{" +
                "sueldo=" + sueldo +
                ", empleado_dni='" + empleado_dni + '\'' +
                '}';
    }
}
