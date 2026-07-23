package com.ecosphere.mapper;

import com.ecosphere.dto.NotificationDto;
import com.ecosphere.entity.Notification;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface NotificationMapper {

    NotificationDto toDto(Notification entity);
    List<NotificationDto> toDtoList(List<Notification> entities);
}
