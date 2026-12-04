package com.christian.gestionominas.empleado.infrastructure.persistence;

import com.christian.gestionominas.empleado.domain.Empleado;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EmpleadoMapper {

    @Mapping(source = "id_empleado", target = "id")
    Empleado toDomain(EmpleadoEntity empleadoEntity);

    @Mapping(source = "id", target = "id_empleado")
    EmpleadoEntity toEntity(Empleado empleado);
}
