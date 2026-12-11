package com.christian.gestionominas.nomina.infraestructure.persistence;
import com.christian.gestionominas.nomina.domain.Nomina;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface NominaMapper {

    //Como hay una variable con el mismo nombre en ambios objetos no es necesario
    //poner el @Mapping con el source y el target
    @Mapping(source = "empleadoEntity.dni", target = "empleado_dni")
    Nomina toDomain(NominaEntity nominaEntity);

    //Lo mismo que el comentario de arriba
    @Mapping(target = "empleadoEntity", ignore = true)
    NominaEntity toEntity(Nomina nomina);
}
