package com.christian.gestionominas.empleado.infrastructure.persistence;

import jakarta.persistence.*;
import lombok.Generated;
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
    private String nombre_empleado;

    @Column(name = "dni_empleado")
    private String dni_empleado;

    @Column(name = "sexo_empleado")
    private Character sexo_empleado;

    @Column(name = "categoria_empleado")
    private Integer categoria_empleado;

    @Column(name = "anyos_empleado")
    private Integer anyos_empleado;

    public EmpleadoEntity(Integer id_empleado, String nombre_empleado, String dni_empleado, Character sexo_empleado, Integer categoria_empleado, Integer anyos_empleado) {
        this.id_empleado = id_empleado;
        this.nombre_empleado = nombre_empleado;
        this.dni_empleado = dni_empleado;
        this.sexo_empleado = sexo_empleado;
        this.categoria_empleado = categoria_empleado;
        this.anyos_empleado = anyos_empleado;
    }

    public EmpleadoEntity() {

    }

    public void setId_empleado(Integer id_empleado) {
        this.id_empleado = id_empleado;
    }

    public Integer getId_empleado() {
        return id_empleado;
    }
}
