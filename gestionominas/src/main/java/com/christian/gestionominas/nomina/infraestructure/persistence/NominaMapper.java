package com.christian.gestionominas.nomina.infraestructure.persistence;

import com.christian.gestionominas.nomina.domain.Nomina;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface NominaMapper {

    @Mapping(source = "nomina_id", target = "nomina_id")
    Nomina toDomain(NominaEntity nominaEntity);

    @Mapping(source = "nomina_id", target = "nomina_id")
    NominaEntity toEntity(Nomina nomina);
}
