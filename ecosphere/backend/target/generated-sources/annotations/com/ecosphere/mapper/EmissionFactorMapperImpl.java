package com.ecosphere.mapper;

import com.ecosphere.dto.EmissionFactorDto;
import com.ecosphere.entity.EmissionFactor;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-24T01:55:02+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.46.100.v20260624-0231, environment: Java 21.0.11 (Eclipse Adoptium)"
)
@Component
public class EmissionFactorMapperImpl implements EmissionFactorMapper {

    @Override
    public EmissionFactorDto toDto(EmissionFactor entity) {
        if ( entity == null ) {
            return null;
        }

        EmissionFactorDto emissionFactorDto = new EmissionFactorDto();

        emissionFactorDto.setCategory( entity.getCategory() );
        emissionFactorDto.setCo2Unit( entity.getCo2Unit() );
        emissionFactorDto.setDescription( entity.getDescription() );
        emissionFactorDto.setFactorValue( entity.getFactorValue() );
        emissionFactorDto.setId( entity.getId() );
        emissionFactorDto.setName( entity.getName() );
        emissionFactorDto.setSourceType( entity.getSourceType() );
        emissionFactorDto.setStatus( entity.getStatus() );
        emissionFactorDto.setUnit( entity.getUnit() );
        emissionFactorDto.setValidFrom( entity.getValidFrom() );
        emissionFactorDto.setValidTo( entity.getValidTo() );

        return emissionFactorDto;
    }

    @Override
    public List<EmissionFactorDto> toDtoList(List<EmissionFactor> entities) {
        if ( entities == null ) {
            return null;
        }

        List<EmissionFactorDto> list = new ArrayList<EmissionFactorDto>( entities.size() );
        for ( EmissionFactor emissionFactor : entities ) {
            list.add( toDto( emissionFactor ) );
        }

        return list;
    }

    @Override
    public EmissionFactor toEntity(EmissionFactorDto dto) {
        if ( dto == null ) {
            return null;
        }

        EmissionFactor.EmissionFactorBuilder emissionFactor = EmissionFactor.builder();

        emissionFactor.category( dto.getCategory() );
        emissionFactor.co2Unit( dto.getCo2Unit() );
        emissionFactor.description( dto.getDescription() );
        emissionFactor.factorValue( dto.getFactorValue() );
        emissionFactor.id( dto.getId() );
        emissionFactor.name( dto.getName() );
        emissionFactor.sourceType( dto.getSourceType() );
        emissionFactor.status( dto.getStatus() );
        emissionFactor.unit( dto.getUnit() );
        emissionFactor.validFrom( dto.getValidFrom() );
        emissionFactor.validTo( dto.getValidTo() );

        return emissionFactor.build();
    }

    @Override
    public void updateEntity(EmissionFactorDto dto, EmissionFactor entity) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getCategory() != null ) {
            entity.setCategory( dto.getCategory() );
        }
        if ( dto.getCo2Unit() != null ) {
            entity.setCo2Unit( dto.getCo2Unit() );
        }
        if ( dto.getDescription() != null ) {
            entity.setDescription( dto.getDescription() );
        }
        if ( dto.getFactorValue() != null ) {
            entity.setFactorValue( dto.getFactorValue() );
        }
        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getName() != null ) {
            entity.setName( dto.getName() );
        }
        if ( dto.getSourceType() != null ) {
            entity.setSourceType( dto.getSourceType() );
        }
        if ( dto.getStatus() != null ) {
            entity.setStatus( dto.getStatus() );
        }
        if ( dto.getUnit() != null ) {
            entity.setUnit( dto.getUnit() );
        }
        if ( dto.getValidFrom() != null ) {
            entity.setValidFrom( dto.getValidFrom() );
        }
        if ( dto.getValidTo() != null ) {
            entity.setValidTo( dto.getValidTo() );
        }
    }
}
