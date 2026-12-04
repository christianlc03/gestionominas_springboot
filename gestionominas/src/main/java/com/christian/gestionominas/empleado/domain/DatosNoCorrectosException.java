package com.christian.gestionominas.empleado.domain;

/**
 * Clase que define una exepcion y que extiende de throwable
 */
public class DatosNoCorrectosException extends Throwable{
    /**
     * Constructor sin parametros
     */
    public DatosNoCorrectosException() {
        super();
    }

    /**
     * Constructor que tiene como parametro el mensaje que describe la excepcion
     * @param message
     */
    public DatosNoCorrectosException(String message) {
        super(message);
    }
}
