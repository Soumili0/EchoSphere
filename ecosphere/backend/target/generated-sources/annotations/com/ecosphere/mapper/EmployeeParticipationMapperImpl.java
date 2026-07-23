package com.ecosphere.mapper;

import com.ecosphere.dto.EmployeeParticipationDto;
import com.ecosphere.entity.CsrActivity;
import com.ecosphere.entity.EmployeeParticipation;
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
public class EmployeeParticipationMapperImpl implements EmployeeParticipationMapper {

    @Override
    public EmployeeParticipationDto toDto(EmployeeParticipation entity) {
        if ( entity == null ) {
            return null;
        }

        EmployeeParticipationDto employeeParticipationDto = new EmployeeParticipationDto();

        employeeParticipationDto.setEmployeeId( entityEmployeeId( entity ) );
        employeeParticipationDto.setEmployeeAvatar( entityEmployeeAvatarUrl( entity ) );
        employeeParticipationDto.setActivityId( entityActivityId( entity ) );
        employeeParticipationDto.setActivityTitle( entityActivityTitle( entity ) );
        employeeParticipationDto.setApprovedById( entityApprovedById( entity ) );
        employeeParticipationDto.setApprovalStatus( entity.getApprovalStatus() );
        employeeParticipationDto.setApprovedAt( entity.getApprovedAt() );
        employeeParticipationDto.setCompletionDate( entity.getCompletionDate() );
        employeeParticipationDto.setCreatedAt( entity.getCreatedAt() );
        employeeParticipationDto.setId( entity.getId() );
        employeeParticipationDto.setPointsEarned( entity.getPointsEarned() );
        employeeParticipationDto.setProofFileName( entity.getProofFileName() );
        employeeParticipationDto.setProofUrl( entity.getProofUrl() );
        employeeParticipationDto.setRemarks( entity.getRemarks() );

        employeeParticipationDto.setEmployeeName( entity.getEmployee() != null ? entity.getEmployee().getFullName() : null );
        employeeParticipationDto.setApprovedByName( entity.getApprovedBy() != null ? entity.getApprovedBy().getFullName() : null );

        return employeeParticipationDto;
    }

    @Override
    public List<EmployeeParticipationDto> toDtoList(List<EmployeeParticipation> entities) {
        if ( entities == null ) {
            return null;
        }

        List<EmployeeParticipationDto> list = new ArrayList<EmployeeParticipationDto>( entities.size() );
        for ( EmployeeParticipation employeeParticipation : entities ) {
            list.add( toDto( employeeParticipation ) );
        }

        return list;
    }

    private Long entityEmployeeId(EmployeeParticipation employeeParticipation) {
        if ( employeeParticipation == null ) {
            return null;
        }
        User employee = employeeParticipation.getEmployee();
        if ( employee == null ) {
            return null;
        }
        Long id = employee.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityEmployeeAvatarUrl(EmployeeParticipation employeeParticipation) {
        if ( employeeParticipation == null ) {
            return null;
        }
        User employee = employeeParticipation.getEmployee();
        if ( employee == null ) {
            return null;
        }
        String avatarUrl = employee.getAvatarUrl();
        if ( avatarUrl == null ) {
            return null;
        }
        return avatarUrl;
    }

    private Long entityActivityId(EmployeeParticipation employeeParticipation) {
        if ( employeeParticipation == null ) {
            return null;
        }
        CsrActivity activity = employeeParticipation.getActivity();
        if ( activity == null ) {
            return null;
        }
        Long id = activity.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityActivityTitle(EmployeeParticipation employeeParticipation) {
        if ( employeeParticipation == null ) {
            return null;
        }
        CsrActivity activity = employeeParticipation.getActivity();
        if ( activity == null ) {
            return null;
        }
        String title = activity.getTitle();
        if ( title == null ) {
            return null;
        }
        return title;
    }

    private Long entityApprovedById(EmployeeParticipation employeeParticipation) {
        if ( employeeParticipation == null ) {
            return null;
        }
        User approvedBy = employeeParticipation.getApprovedBy();
        if ( approvedBy == null ) {
            return null;
        }
        Long id = approvedBy.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
