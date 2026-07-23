package com.ecosphere.mapper;

import com.ecosphere.dto.EnvironmentalGoalDto;
import com.ecosphere.entity.Department;
import com.ecosphere.entity.EnvironmentalGoal;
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
public class EnvironmentalGoalMapperImpl implements EnvironmentalGoalMapper {

    @Override
    public EnvironmentalGoalDto toDto(EnvironmentalGoal entity) {
        if ( entity == null ) {
            return null;
        }

        EnvironmentalGoalDto environmentalGoalDto = new EnvironmentalGoalDto();

        environmentalGoalDto.setDepartmentId( entityDepartmentId( entity ) );
        environmentalGoalDto.setDepartmentName( entityDepartmentName( entity ) );
        environmentalGoalDto.setCurrentValue( entity.getCurrentValue() );
        environmentalGoalDto.setDescription( entity.getDescription() );
        environmentalGoalDto.setEndDate( entity.getEndDate() );
        environmentalGoalDto.setId( entity.getId() );
        environmentalGoalDto.setMetricType( entity.getMetricType() );
        environmentalGoalDto.setStartDate( entity.getStartDate() );
        environmentalGoalDto.setStatus( entity.getStatus() );
        environmentalGoalDto.setTargetValue( entity.getTargetValue() );
        environmentalGoalDto.setTitle( entity.getTitle() );
        environmentalGoalDto.setUnit( entity.getUnit() );

        return environmentalGoalDto;
    }

    @Override
    public List<EnvironmentalGoalDto> toDtoList(List<EnvironmentalGoal> entities) {
        if ( entities == null ) {
            return null;
        }

        List<EnvironmentalGoalDto> list = new ArrayList<EnvironmentalGoalDto>( entities.size() );
        for ( EnvironmentalGoal environmentalGoal : entities ) {
            list.add( toDto( environmentalGoal ) );
        }

        return list;
    }

    @Override
    public EnvironmentalGoal toEntity(EnvironmentalGoalDto dto) {
        if ( dto == null ) {
            return null;
        }

        EnvironmentalGoal.EnvironmentalGoalBuilder environmentalGoal = EnvironmentalGoal.builder();

        environmentalGoal.currentValue( dto.getCurrentValue() );
        environmentalGoal.description( dto.getDescription() );
        environmentalGoal.endDate( dto.getEndDate() );
        environmentalGoal.id( dto.getId() );
        environmentalGoal.metricType( dto.getMetricType() );
        environmentalGoal.startDate( dto.getStartDate() );
        environmentalGoal.status( dto.getStatus() );
        environmentalGoal.targetValue( dto.getTargetValue() );
        environmentalGoal.title( dto.getTitle() );
        environmentalGoal.unit( dto.getUnit() );

        return environmentalGoal.build();
    }

    @Override
    public void updateEntity(EnvironmentalGoalDto dto, EnvironmentalGoal entity) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getCurrentValue() != null ) {
            entity.setCurrentValue( dto.getCurrentValue() );
        }
        if ( dto.getDescription() != null ) {
            entity.setDescription( dto.getDescription() );
        }
        if ( dto.getEndDate() != null ) {
            entity.setEndDate( dto.getEndDate() );
        }
        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getMetricType() != null ) {
            entity.setMetricType( dto.getMetricType() );
        }
        if ( dto.getStartDate() != null ) {
            entity.setStartDate( dto.getStartDate() );
        }
        if ( dto.getStatus() != null ) {
            entity.setStatus( dto.getStatus() );
        }
        if ( dto.getTargetValue() != null ) {
            entity.setTargetValue( dto.getTargetValue() );
        }
        if ( dto.getTitle() != null ) {
            entity.setTitle( dto.getTitle() );
        }
        if ( dto.getUnit() != null ) {
            entity.setUnit( dto.getUnit() );
        }
    }

    private Long entityDepartmentId(EnvironmentalGoal environmentalGoal) {
        if ( environmentalGoal == null ) {
            return null;
        }
        Department department = environmentalGoal.getDepartment();
        if ( department == null ) {
            return null;
        }
        Long id = department.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityDepartmentName(EnvironmentalGoal environmentalGoal) {
        if ( environmentalGoal == null ) {
            return null;
        }
        Department department = environmentalGoal.getDepartment();
        if ( department == null ) {
            return null;
        }
        String name = department.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }
}
