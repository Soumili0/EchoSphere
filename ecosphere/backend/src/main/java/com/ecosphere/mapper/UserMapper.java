package com.ecosphere.mapper;

import com.ecosphere.dto.UserDto;
import com.ecosphere.entity.User;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {

    @Mapping(target = "departmentId",   source = "department.id")
    @Mapping(target = "departmentName", source = "department.name")
    @Mapping(target = "fullName",       expression = "java(entity.getFullName())")
    UserDto toDto(User entity);

    List<UserDto> toDtoList(List<User> entities);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "department",    ignore = true)
    @Mapping(target = "badges",        ignore = true)
    @Mapping(target = "redemptions",   ignore = true)
    @Mapping(target = "passwordHash",  ignore = true)
    void updateEntity(UserDto dto, @MappingTarget User entity);
}
