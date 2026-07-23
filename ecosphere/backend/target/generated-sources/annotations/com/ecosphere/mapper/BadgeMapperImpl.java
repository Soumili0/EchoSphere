package com.ecosphere.mapper;

import com.ecosphere.dto.BadgeDto;
import com.ecosphere.dto.EmployeeBadgeDto;
import com.ecosphere.entity.Badge;
import com.ecosphere.entity.EmployeeBadge;
import com.ecosphere.entity.User;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-24T01:55:01+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.46.100.v20260624-0231, environment: Java 21.0.11 (Eclipse Adoptium)"
)
@Component
public class BadgeMapperImpl implements BadgeMapper {

    @Override
    public BadgeDto toDto(Badge entity) {
        if ( entity == null ) {
            return null;
        }

        BadgeDto badgeDto = new BadgeDto();

        badgeDto.setCategory( entity.getCategory() );
        badgeDto.setDescription( entity.getDescription() );
        badgeDto.setIconUrl( entity.getIconUrl() );
        badgeDto.setId( entity.getId() );
        badgeDto.setName( entity.getName() );
        badgeDto.setRuleValue( entity.getRuleValue() );
        badgeDto.setStatus( entity.getStatus() );
        badgeDto.setUnlockRule( entity.getUnlockRule() );

        return badgeDto;
    }

    @Override
    public List<BadgeDto> toDtoList(List<Badge> entities) {
        if ( entities == null ) {
            return null;
        }

        List<BadgeDto> list = new ArrayList<BadgeDto>( entities.size() );
        for ( Badge badge : entities ) {
            list.add( toDto( badge ) );
        }

        return list;
    }

    @Override
    public Badge toEntity(BadgeDto dto) {
        if ( dto == null ) {
            return null;
        }

        Badge.BadgeBuilder badge = Badge.builder();

        badge.category( dto.getCategory() );
        badge.description( dto.getDescription() );
        badge.iconUrl( dto.getIconUrl() );
        badge.id( dto.getId() );
        badge.name( dto.getName() );
        badge.ruleValue( dto.getRuleValue() );
        badge.status( dto.getStatus() );
        badge.unlockRule( dto.getUnlockRule() );

        return badge.build();
    }

    @Override
    public void updateEntity(BadgeDto dto, Badge entity) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getCategory() != null ) {
            entity.setCategory( dto.getCategory() );
        }
        if ( dto.getDescription() != null ) {
            entity.setDescription( dto.getDescription() );
        }
        if ( dto.getIconUrl() != null ) {
            entity.setIconUrl( dto.getIconUrl() );
        }
        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getName() != null ) {
            entity.setName( dto.getName() );
        }
        if ( dto.getRuleValue() != null ) {
            entity.setRuleValue( dto.getRuleValue() );
        }
        if ( dto.getStatus() != null ) {
            entity.setStatus( dto.getStatus() );
        }
        if ( dto.getUnlockRule() != null ) {
            entity.setUnlockRule( dto.getUnlockRule() );
        }
    }

    @Override
    public EmployeeBadgeDto toEmployeeBadgeDto(EmployeeBadge entity) {
        if ( entity == null ) {
            return null;
        }

        EmployeeBadgeDto employeeBadgeDto = new EmployeeBadgeDto();

        employeeBadgeDto.setEmployeeId( entityEmployeeId( entity ) );
        employeeBadgeDto.setBadgeId( entityBadgeId( entity ) );
        employeeBadgeDto.setBadgeName( entityBadgeName( entity ) );
        employeeBadgeDto.setBadgeIconUrl( entityBadgeIconUrl( entity ) );
        employeeBadgeDto.setBadgeCategory( entityBadgeCategory( entity ) );
        employeeBadgeDto.setAutoAwarded( entity.getAutoAwarded() );
        employeeBadgeDto.setAwardedAt( entity.getAwardedAt() );
        employeeBadgeDto.setId( entity.getId() );

        employeeBadgeDto.setEmployeeName( entity.getEmployee() != null ? entity.getEmployee().getFullName() : null );

        return employeeBadgeDto;
    }

    @Override
    public List<EmployeeBadgeDto> toEmployeeBadgeDtoList(List<EmployeeBadge> entities) {
        if ( entities == null ) {
            return null;
        }

        List<EmployeeBadgeDto> list = new ArrayList<EmployeeBadgeDto>( entities.size() );
        for ( EmployeeBadge employeeBadge : entities ) {
            list.add( toEmployeeBadgeDto( employeeBadge ) );
        }

        return list;
    }

    private Long entityEmployeeId(EmployeeBadge employeeBadge) {
        if ( employeeBadge == null ) {
            return null;
        }
        User employee = employeeBadge.getEmployee();
        if ( employee == null ) {
            return null;
        }
        Long id = employee.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long entityBadgeId(EmployeeBadge employeeBadge) {
        if ( employeeBadge == null ) {
            return null;
        }
        Badge badge = employeeBadge.getBadge();
        if ( badge == null ) {
            return null;
        }
        Long id = badge.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityBadgeName(EmployeeBadge employeeBadge) {
        if ( employeeBadge == null ) {
            return null;
        }
        Badge badge = employeeBadge.getBadge();
        if ( badge == null ) {
            return null;
        }
        String name = badge.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }

    private String entityBadgeIconUrl(EmployeeBadge employeeBadge) {
        if ( employeeBadge == null ) {
            return null;
        }
        Badge badge = employeeBadge.getBadge();
        if ( badge == null ) {
            return null;
        }
        String iconUrl = badge.getIconUrl();
        if ( iconUrl == null ) {
            return null;
        }
        return iconUrl;
    }

    private String entityBadgeCategory(EmployeeBadge employeeBadge) {
        if ( employeeBadge == null ) {
            return null;
        }
        Badge badge = employeeBadge.getBadge();
        if ( badge == null ) {
            return null;
        }
        String category = badge.getCategory();
        if ( category == null ) {
            return null;
        }
        return category;
    }
}
