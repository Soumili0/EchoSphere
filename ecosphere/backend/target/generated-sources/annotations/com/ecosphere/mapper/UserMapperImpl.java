package com.ecosphere.mapper;

import com.ecosphere.dto.UserDto;
import com.ecosphere.entity.Department;
import com.ecosphere.entity.User;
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
public class UserMapperImpl implements UserMapper {

    @Override
    public UserDto toDto(User entity) {
        if ( entity == null ) {
            return null;
        }

        UserDto userDto = new UserDto();

        userDto.setDepartmentId( entityDepartmentId( entity ) );
        userDto.setDepartmentName( entityDepartmentName( entity ) );
        userDto.setAvatarUrl( entity.getAvatarUrl() );
        userDto.setCreatedAt( entity.getCreatedAt() );
        userDto.setDateOfJoining( entity.getDateOfJoining() );
        userDto.setEmail( entity.getEmail() );
        userDto.setEmployeeId( entity.getEmployeeId() );
        userDto.setFirstName( entity.getFirstName() );
        userDto.setGender( entity.getGender() );
        userDto.setId( entity.getId() );
        userDto.setIsActive( entity.getIsActive() );
        userDto.setJobTitle( entity.getJobTitle() );
        userDto.setLastName( entity.getLastName() );
        userDto.setPhone( entity.getPhone() );
        userDto.setRedeemablePoints( entity.getRedeemablePoints() );
        userDto.setRole( entity.getRole() );
        userDto.setXpPoints( entity.getXpPoints() );

        userDto.setFullName( entity.getFullName() );

        return userDto;
    }

    @Override
    public List<UserDto> toDtoList(List<User> entities) {
        if ( entities == null ) {
            return null;
        }

        List<UserDto> list = new ArrayList<UserDto>( entities.size() );
        for ( User user : entities ) {
            list.add( toDto( user ) );
        }

        return list;
    }

    @Override
    public void updateEntity(UserDto dto, User entity) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getCreatedAt() != null ) {
            entity.setCreatedAt( dto.getCreatedAt() );
        }
        if ( dto.getAvatarUrl() != null ) {
            entity.setAvatarUrl( dto.getAvatarUrl() );
        }
        if ( dto.getDateOfJoining() != null ) {
            entity.setDateOfJoining( dto.getDateOfJoining() );
        }
        if ( dto.getEmail() != null ) {
            entity.setEmail( dto.getEmail() );
        }
        if ( dto.getEmployeeId() != null ) {
            entity.setEmployeeId( dto.getEmployeeId() );
        }
        if ( dto.getFirstName() != null ) {
            entity.setFirstName( dto.getFirstName() );
        }
        if ( dto.getGender() != null ) {
            entity.setGender( dto.getGender() );
        }
        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getIsActive() != null ) {
            entity.setIsActive( dto.getIsActive() );
        }
        if ( dto.getJobTitle() != null ) {
            entity.setJobTitle( dto.getJobTitle() );
        }
        if ( dto.getLastName() != null ) {
            entity.setLastName( dto.getLastName() );
        }
        if ( dto.getPhone() != null ) {
            entity.setPhone( dto.getPhone() );
        }
        if ( dto.getRedeemablePoints() != null ) {
            entity.setRedeemablePoints( dto.getRedeemablePoints() );
        }
        if ( dto.getRole() != null ) {
            entity.setRole( dto.getRole() );
        }
        if ( dto.getXpPoints() != null ) {
            entity.setXpPoints( dto.getXpPoints() );
        }
    }

    private Long entityDepartmentId(User user) {
        if ( user == null ) {
            return null;
        }
        Department department = user.getDepartment();
        if ( department == null ) {
            return null;
        }
        Long id = department.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityDepartmentName(User user) {
        if ( user == null ) {
            return null;
        }
        Department department = user.getDepartment();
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
