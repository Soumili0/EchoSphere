package com.ecosphere.mapper;

import com.ecosphere.dto.NotificationDto;
import com.ecosphere.entity.Notification;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-24T01:54:59+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.46.100.v20260624-0231, environment: Java 21.0.11 (Eclipse Adoptium)"
)
@Component
public class NotificationMapperImpl implements NotificationMapper {

    @Override
    public NotificationDto toDto(Notification entity) {
        if ( entity == null ) {
            return null;
        }

        NotificationDto notificationDto = new NotificationDto();

        notificationDto.setChannel( entity.getChannel() );
        notificationDto.setCreatedAt( entity.getCreatedAt() );
        notificationDto.setId( entity.getId() );
        notificationDto.setIsRead( entity.getIsRead() );
        notificationDto.setMessage( entity.getMessage() );
        notificationDto.setReadAt( entity.getReadAt() );
        notificationDto.setReferenceId( entity.getReferenceId() );
        notificationDto.setReferenceType( entity.getReferenceType() );
        notificationDto.setTitle( entity.getTitle() );
        notificationDto.setType( entity.getType() );

        return notificationDto;
    }

    @Override
    public List<NotificationDto> toDtoList(List<Notification> entities) {
        if ( entities == null ) {
            return null;
        }

        List<NotificationDto> list = new ArrayList<NotificationDto>( entities.size() );
        for ( Notification notification : entities ) {
            list.add( toDto( notification ) );
        }

        return list;
    }
}
