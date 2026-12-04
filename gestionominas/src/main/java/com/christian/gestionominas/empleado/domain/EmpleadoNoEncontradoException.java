package com.christian.gestionominas.empleado.domain;

public class EmpleadoNoEncontradoException extends Throwable {
    public EmpleadoNoEncontradoException() {
        super();
    }

    public EmpleadoNoEncontradoException(String message) {
        super(message);
    }

    public EmpleadoNoEncontradoException(String message, Throwable cause) {
        super(message, cause);
    }
}
