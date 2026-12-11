package com.christian.gestionominas.empleado.domain;

public class Empleado extends Persona {

    private int id;
    private Integer categoria;
    private Integer anyos;

    public Empleado(){
        super();
    }

    /**
     * Constructor de la clase empleado, valida tambien la categoria y los anyos
     * @param nombre
     * @param dni
     * @param sexo
     * @param categoria
     * @param anyos
     * @throws DatosNoCorrectosException
     */
    public Empleado(int empleado_id, String nombre, String dni, char sexo, Integer categoria, Integer anyos) throws DatosNoCorrectosException {
        super(nombre, dni, sexo);
        if(categoria < 1 || categoria > 10 || anyos < 0){
            throw new DatosNoCorrectosException("---- Datos no correctos ----");
        }
        this.id = empleado_id;
        this.categoria = categoria;
        this.anyos = anyos;
    }

    /**
     * Consntructor de la clase empleado sin categoria ni anyo
     * @param nombre
     * @param dni
     * @param sexo
     */
    public Empleado(String nombre, String dni, char sexo) {
        super(nombre, dni, sexo);
        this.categoria = 1;
        this.anyos = 0;
    }

    public int getId(){
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    /**
     * Metodo que devuelve la categoria
     * @return
     */
    public Integer getCategoria(){
        return this.categoria;
    }

    /**
     * Metodo que establece la categoria
     * @param categoria
     */
    public void setCategoria(int categoria){
        this.categoria = categoria;
    }

    public Integer getAnyos(){
        return anyos;
    }

    public void setAnyos(Integer anyos) {
        this.anyos = anyos;
    }

    /**
     * Metodo que incrementa en uno los anyos
     */
    public void incrAnyo(){
        this.anyos++;
    }

    /**
     * Metodo que muestra por linea de comandos todos los atributos de empleado
     */
    public void imprime(){
        System.out.println("---- Nombre: " + nombre);
        System.out.println("---- DNI: " + dni);
        System.out.println("---- Sexo: " + sexo);
        System.out.println("---- Categoria: " + getCategoria() + "|| Anios: " + anyos);
        System.out.println("------------");
    }

    public String lineaFormateada(){
        return nombre + "," + dni + "," + sexo + "," + categoria + "," + anyos;
    }

    /**
     * Metodo que devuelve todos los atributos de empleado en un String
     * @return
     */
    @Override
    public String toString() {
        return "Empleado{" +
                "id=" + id +
                "categoria=" + categoria +
                ", anyos=" + anyos +
                ", nombre='" + nombre + '\'' +
                ", dni='" + dni + '\'' +
                ", sexo=" + sexo +
                '}';
    }
}
