package com.christian.gestionominas.empleado.infrastructure.persistence;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity(name = "EmpleadoEntity")
@Table(name = "empleados")
@Getter
@Setter
public class EmpleadoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_empleado")
    private Integer id_empleado;

    @Column(name = "nombre_empleado")
    private String nombre;

    @Column(name = "dni_empleado", unique = true)
    private String dni;

    @Column(name = "sexo_empleado")
    private Character sexo;

    @Column(name = "categoria_empleado")
    private Integer categoria;

    @Column(name = "anyos_empleado")
    private Integer anyos;

    public EmpleadoEntity(Integer id_empleado, String nombre, String dni, Character sexo, Integer categoria, Integer anyos) {
        this.id_empleado = id_empleado;
        this.nombre = nombre;
        this.dni = dni;
        this.sexo = sexo;
        this.categoria = categoria;
        this.anyos = anyos;
    }

    public EmpleadoEntity() {

    }

    public void setId_empleado(Integer id_empleado) {
        this.id_empleado = id_empleado;
    }

    public Integer getId_empleado() {
        return id_empleado;
    }

    @Override
    public String toString() {
        return "EmpleadoEntity{" +
                "id_empleado=" + id_empleado +
                ", nombre='" + nombre + '\'' +
                ", dni='" + dni + '\'' +
                ", sexo=" + sexo +
                ", categoria=" + categoria +
                ", anyos=" + anyos +
                '}';
    }
}
