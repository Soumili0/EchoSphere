package com.ecosphere.mapper;

import com.ecosphere.dto.CsrActivityDto;
import com.ecosphere.entity.Category;
import com.ecosphere.entity.CsrActivity;
import com.ecosphere.entity.Department;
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
public class CsrActivityMapperImpl implements CsrActivityMapper {

    @Override
    public CsrActivityDto toDto(CsrActivity entity) {
        if ( entity == null ) {
            return null;
        }

        CsrActivityDto csrActivityDto = new CsrActivityDto();

        csrActivityDto.setCategoryId( entityCategoryId( entity ) );
        csrActivityDto.setCategoryName( entityCategoryName( entity ) );
        csrActivityDto.setOrganizerId( entityOrganizerId( entity ) );
        csrActivityDto.setDepartmentId( entityDepartmentId( entity ) );
        csrActivityDto.setDepartmentName( entityDepartmentName( entity ) );
        csrActivityDto.setActivityDate( entity.getActivityDate() );
        csrActivityDto.setCreatedAt( entity.getCreatedAt() );
        csrActivityDto.setDeadline( entity.getDeadline() );
        csrActivityDto.setDescription( entity.getDescription() );
        csrActivityDto.setEvidenceRequired( entity.getEvidenceRequired() );
        csrActivityDto.setId( entity.getId() );
        csrActivityDto.setMaxParticipants( entity.getMaxParticipants() );
        csrActivityDto.setPointsReward( entity.getPointsReward() );
        csrActivityDto.setStatus( entity.getStatus() );
        csrActivityDto.setTitle( entity.getTitle() );

        csrActivityDto.setOrganizerName( entity.getOrganizer() != null ? entity.getOrganizer().getFullName() : null );
        csrActivityDto.setParticipantCount( entity.getParticipations() != null ? entity.getParticipations().size() : 0 );

        return csrActivityDto;
    }

    @Override
    public List<CsrActivityDto> toDtoList(List<CsrActivity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<CsrActivityDto> list = new ArrayList<CsrActivityDto>( entities.size() );
        for ( CsrActivity csrActivity : entities ) {
            list.add( toDto( csrActivity ) );
        }

        return list;
    }

    @Override
    public CsrActivity toEntity(CsrActivityDto dto) {
        if ( dto == null ) {
            return null;
        }

        CsrActivity.CsrActivityBuilder csrActivity = CsrActivity.builder();

        csrActivity.activityDate( dto.getActivityDate() );
        csrActivity.deadline( dto.getDeadline() );
        csrActivity.description( dto.getDescription() );
        csrActivity.evidenceRequired( dto.getEvidenceRequired() );
        csrActivity.id( dto.getId() );
        csrActivity.maxParticipants( dto.getMaxParticipants() );
        csrActivity.pointsReward( dto.getPointsReward() );
        csrActivity.status( dto.getStatus() );
        csrActivity.title( dto.getTitle() );

        return csrActivity.build();
    }

    @Override
    public void updateEntity(CsrActivityDto dto, CsrActivity entity) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getCreatedAt() != null ) {
            entity.setCreatedAt( dto.getCreatedAt() );
        }
        if ( dto.getActivityDate() != null ) {
            entity.setActivityDate( dto.getActivityDate() );
        }
        if ( dto.getDeadline() != null ) {
            entity.setDeadline( dto.getDeadline() );
        }
        if ( dto.getDescription() != null ) {
            entity.setDescription( dto.getDescription() );
        }
        if ( dto.getEvidenceRequired() != null ) {
            entity.setEvidenceRequired( dto.getEvidenceRequired() );
        }
        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getMaxParticipants() != null ) {
            entity.setMaxParticipants( dto.getMaxParticipants() );
        }
        if ( dto.getPointsReward() != null ) {
            entity.setPointsReward( dto.getPointsReward() );
        }
        if ( dto.getStatus() != null ) {
            entity.setStatus( dto.getStatus() );
        }
        if ( dto.getTitle() != null ) {
            entity.setTitle( dto.getTitle() );
        }
    }

    private Long entityCategoryId(CsrActivity csrActivity) {
        if ( csrActivity == null ) {
            return null;
        }
        Category category = csrActivity.getCategory();
        if ( category == null ) {
            return null;
        }
        Long id = category.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityCategoryName(CsrActivity csrActivity) {
        if ( csrActivity == null ) {
            return null;
        }
        Category category = csrActivity.getCategory();
        if ( category == null ) {
            return null;
        }
        String name = category.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }

    private Long entityOrganizerId(CsrActivity csrActivity) {
        if ( csrActivity == null ) {
            return null;
        }
        User organizer = csrActivity.getOrganizer();
        if ( organizer == null ) {
            return null;
        }
        Long id = organizer.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long entityDepartmentId(CsrActivity csrActivity) {
        if ( csrActivity == null ) {
            return null;
        }
        Department department = csrActivity.getDepartment();
        if ( department == null ) {
            return null;
        }
        Long id = department.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityDepartmentName(CsrActivity csrActivity) {
        if ( csrActivity == null ) {
            return null;
        }
        Department department = csrActivity.getDepartment();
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
