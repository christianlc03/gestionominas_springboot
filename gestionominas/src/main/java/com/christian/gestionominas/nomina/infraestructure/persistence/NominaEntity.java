package com.christian.gestionominas.nomina.infraestructure.persistence;

import com.christian.gestionominas.empleado.infrastructure.persistence.EmpleadoEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity(name = "NominaEntity")
@Table(name = "nomina")
@Getter
@Setter
public class NominaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "nomina_id")
    private Integer nomina_id;

    @Column(name = "sueldo")
    private double sueldo;

    /**
     * Se suele poner unique en el JoinColumn cuando es OneToOne para asegurar
     * que en la base de datos no se repita el mismo empleado en dos nominas.
     */
    @OneToOne
    @JoinColumn(name = "empleado_dni", referencedColumnName = "dni_empleado", unique = true)
    private EmpleadoEntity empleadoEntity;

    public NominaEntity(double sueldo, EmpleadoEntity empleadoEntity) {
        this.sueldo = sueldo;
        this.empleadoEntity = empleadoEntity;
    }

    public NominaEntity() {

    }

    public Integer getNomina_id() {
        return nomina_id;
    }

    @Override
    public String toString() {
        return "NominaEntity{" +
                "nomina_id=" + nomina_id +
                ", sueldo=" + sueldo +
                ", empleadoEntity=" + empleadoEntity +
                '}';
    }
}
