package com.christian.gestionominas.nomina.domain;

import com.christian.gestionominas.empleado.domain.Empleado;

public class CalculadoraSueldo {
    private static final int SUELDO_BASE[] = {50000, 70000, 90000, 110000, 130000,
            150000, 170000, 190000, 210000, 230000};
    /**
     * Metodo que calcula y devuelve el sueldo del empleado
     * en base a sumar el sueldo base y 5000 por el numero de anyos trabajados
     * @param emp
     * @return sueldo
     */
    public static double sueldo(Empleado emp){
        double sueldo = 0f;
        sueldo = SUELDO_BASE[emp.getCategoria()-1] + 5000 * emp.getAnyos();
        return sueldo;
    }
}
