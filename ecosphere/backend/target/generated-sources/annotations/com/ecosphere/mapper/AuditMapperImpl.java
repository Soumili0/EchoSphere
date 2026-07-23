package com.ecosphere.mapper;

import com.ecosphere.dto.AuditDto;
import com.ecosphere.entity.Audit;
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
public class AuditMapperImpl implements AuditMapper {

    @Override
    public AuditDto toDto(Audit entity) {
        if ( entity == null ) {
            return null;
        }

        AuditDto auditDto = new AuditDto();

        auditDto.setDepartmentId( entityDepartmentId( entity ) );
        auditDto.setDepartmentName( entityDepartmentName( entity ) );
        auditDto.setLeadAuditorId( entityLeadAuditorId( entity ) );
        auditDto.setAuditCode( entity.getAuditCode() );
        auditDto.setAuditDate( entity.getAuditDate() );
        auditDto.setCategory( entity.getCategory() );
        auditDto.setCreatedAt( entity.getCreatedAt() );
        auditDto.setEndDate( entity.getEndDate() );
        auditDto.setFindings( entity.getFindings() );
        auditDto.setId( entity.getId() );
        auditDto.setRecommendations( entity.getRecommendations() );
        auditDto.setScore( entity.getScore() );
        auditDto.setStartDate( entity.getStartDate() );
        auditDto.setStatus( entity.getStatus() );
        auditDto.setTitle( entity.getTitle() );

        auditDto.setLeadAuditorName( entity.getLeadAuditor() != null ? entity.getLeadAuditor().getFullName() : null );
        auditDto.setIssueCount( entity.getComplianceIssues() != null ? entity.getComplianceIssues().size() : 0 );

        return auditDto;
    }

    @Override
    public List<AuditDto> toDtoList(List<Audit> entities) {
        if ( entities == null ) {
            return null;
        }

        List<AuditDto> list = new ArrayList<AuditDto>( entities.size() );
        for ( Audit audit : entities ) {
            list.add( toDto( audit ) );
        }

        return list;
    }

    @Override
    public Audit toEntity(AuditDto dto) {
        if ( dto == null ) {
            return null;
        }

        Audit.AuditBuilder audit = Audit.builder();

        audit.auditCode( dto.getAuditCode() );
        audit.auditDate( dto.getAuditDate() );
        audit.category( dto.getCategory() );
        audit.endDate( dto.getEndDate() );
        audit.findings( dto.getFindings() );
        audit.id( dto.getId() );
        audit.recommendations( dto.getRecommendations() );
        audit.score( dto.getScore() );
        audit.startDate( dto.getStartDate() );
        audit.status( dto.getStatus() );
        audit.title( dto.getTitle() );

        return audit.build();
    }

    @Override
    public void updateEntity(AuditDto dto, Audit entity) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getCreatedAt() != null ) {
            entity.setCreatedAt( dto.getCreatedAt() );
        }
        if ( dto.getAuditCode() != null ) {
            entity.setAuditCode( dto.getAuditCode() );
        }
        if ( dto.getAuditDate() != null ) {
            entity.setAuditDate( dto.getAuditDate() );
        }
        if ( dto.getCategory() != null ) {
            entity.setCategory( dto.getCategory() );
        }
        if ( dto.getEndDate() != null ) {
            entity.setEndDate( dto.getEndDate() );
        }
        if ( dto.getFindings() != null ) {
            entity.setFindings( dto.getFindings() );
        }
        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getRecommendations() != null ) {
            entity.setRecommendations( dto.getRecommendations() );
        }
        if ( dto.getScore() != null ) {
            entity.setScore( dto.getScore() );
        }
        if ( dto.getStartDate() != null ) {
            entity.setStartDate( dto.getStartDate() );
        }
        if ( dto.getStatus() != null ) {
            entity.setStatus( dto.getStatus() );
        }
        if ( dto.getTitle() != null ) {
            entity.setTitle( dto.getTitle() );
        }
    }

    private Long entityDepartmentId(Audit audit) {
        if ( audit == null ) {
            return null;
        }
        Department department = audit.getDepartment();
        if ( department == null ) {
            return null;
        }
        Long id = department.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityDepartmentName(Audit audit) {
        if ( audit == null ) {
            return null;
        }
        Department department = audit.getDepartment();
        if ( department == null ) {
            return null;
        }
        String name = department.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }

    private Long entityLeadAuditorId(Audit audit) {
        if ( audit == null ) {
            return null;
        }
        User leadAuditor = audit.getLeadAuditor();
        if ( leadAuditor == null ) {
            return null;
        }
        Long id = leadAuditor.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
