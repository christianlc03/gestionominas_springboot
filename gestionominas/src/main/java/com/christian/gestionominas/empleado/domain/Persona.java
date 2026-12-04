package com.christian.gestionominas.empleado.domain;

/**
 * Esta clase define a una persona
 */
public class Persona {

    /**
     * Los atributos que se declaran abajo son el nombre, dni y sexo de la persona.
     * @param nombre
     * @param dni
     * @param sexo
     */
    public String nombre, dni;
    public char sexo;

    /**
     * Constructor del objeto Persona con los siguientes parametros
     * @param nombre
     * @param dni
     * @param sexo
     */
    public Persona(String nombre, String dni, char sexo) {
        this.nombre = nombre;
        this.dni = dni;
        this.sexo = sexo;
    }

    /**
     * Constructor del objeto Persona con los siguientes parametros
     * @param nombre
     * @param sexo
     */
    public Persona(String nombre, char sexo) {
        this.nombre = nombre;
        this.sexo = sexo;
    }

    public Persona(){

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    /**
     * Metodo que establece el dni
     * @param dni
     */
    public void setDni(String dni) {
        this.dni = dni;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    /**
     * Metodo para mostrar por linea de comandos los atributos de persona
     */
    public void imprime(){
        System.out.println(toString());
    }

    /**
     * Metodo que devuelve los atributos de la clase en formato strings
     * @return String
     */
    @Override
    public String toString() {
        return "Persona{" +
                "nombre='" + nombre + '\'' +
                ", dni='" + dni + '\'' +
                '}';
    }
}
