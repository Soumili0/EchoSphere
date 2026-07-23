package com.ecosphere.mapper;

import com.ecosphere.dto.DepartmentDto;
import com.ecosphere.entity.Department;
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
public class DepartmentMapperImpl implements DepartmentMapper {

    @Override
    public DepartmentDto toDto(Department entity) {
        if ( entity == null ) {
            return null;
        }

        DepartmentDto departmentDto = new DepartmentDto();

        departmentDto.setParentId( entityParentId( entity ) );
        departmentDto.setParentName( entityParentName( entity ) );
        departmentDto.setCode( entity.getCode() );
        departmentDto.setEmployeeCount( entity.getEmployeeCount() );
        departmentDto.setHeadName( entity.getHeadName() );
        departmentDto.setId( entity.getId() );
        departmentDto.setName( entity.getName() );
        departmentDto.setStatus( entity.getStatus() );

        return departmentDto;
    }

    @Override
    public List<DepartmentDto> toDtoList(List<Department> entities) {
        if ( entities == null ) {
            return null;
        }

        List<DepartmentDto> list = new ArrayList<DepartmentDto>( entities.size() );
        for ( Department department : entities ) {
            list.add( toDto( department ) );
        }

        return list;
    }

    @Override
    public Department toEntity(DepartmentDto dto) {
        if ( dto == null ) {
            return null;
        }

        Department.DepartmentBuilder department = Department.builder();

        department.code( dto.getCode() );
        department.employeeCount( dto.getEmployeeCount() );
        department.headName( dto.getHeadName() );
        department.id( dto.getId() );
        department.name( dto.getName() );
        department.status( dto.getStatus() );

        return department.build();
    }

    @Override
    public void updateEntity(DepartmentDto dto, Department entity) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getCode() != null ) {
            entity.setCode( dto.getCode() );
        }
        if ( dto.getEmployeeCount() != null ) {
            entity.setEmployeeCount( dto.getEmployeeCount() );
        }
        if ( dto.getHeadName() != null ) {
            entity.setHeadName( dto.getHeadName() );
        }
        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getName() != null ) {
            entity.setName( dto.getName() );
        }
        if ( dto.getStatus() != null ) {
            entity.setStatus( dto.getStatus() );
        }
    }

    private Long entityParentId(Department department) {
        if ( department == null ) {
            return null;
        }
        Department parent = department.getParent();
        if ( parent == null ) {
            return null;
        }
        Long id = parent.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityParentName(Department department) {
        if ( department == null ) {
            return null;
        }
        Department parent = department.getParent();
        if ( parent == null ) {
            return null;
        }
        String name = parent.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }
}
