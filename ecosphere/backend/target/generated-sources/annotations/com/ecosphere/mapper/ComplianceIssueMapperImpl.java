package com.ecosphere.mapper;

import com.ecosphere.dto.ComplianceIssueDto;
import com.ecosphere.entity.Audit;
import com.ecosphere.entity.ComplianceIssue;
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
public class ComplianceIssueMapperImpl implements ComplianceIssueMapper {

    @Override
    public ComplianceIssueDto toDto(ComplianceIssue entity) {
        if ( entity == null ) {
            return null;
        }

        ComplianceIssueDto complianceIssueDto = new ComplianceIssueDto();

        complianceIssueDto.setAuditId( entityAuditId( entity ) );
        complianceIssueDto.setAuditTitle( entityAuditTitle( entity ) );
        complianceIssueDto.setOwnerId( entityOwnerId( entity ) );
        complianceIssueDto.setDepartmentId( entityDepartmentId( entity ) );
        complianceIssueDto.setDepartmentName( entityDepartmentName( entity ) );
        complianceIssueDto.setCategory( entity.getCategory() );
        complianceIssueDto.setCreatedAt( entity.getCreatedAt() );
        complianceIssueDto.setDescription( entity.getDescription() );
        complianceIssueDto.setDueDate( entity.getDueDate() );
        complianceIssueDto.setId( entity.getId() );
        complianceIssueDto.setOverdueFlagged( entity.getOverdueFlagged() );
        complianceIssueDto.setResolutionNote( entity.getResolutionNote() );
        complianceIssueDto.setResolvedAt( entity.getResolvedAt() );
        complianceIssueDto.setSeverity( entity.getSeverity() );
        complianceIssueDto.setStatus( entity.getStatus() );
        complianceIssueDto.setTitle( entity.getTitle() );

        complianceIssueDto.setOwnerName( entity.getOwner() != null ? entity.getOwner().getFullName() : null );

        return complianceIssueDto;
    }

    @Override
    public List<ComplianceIssueDto> toDtoList(List<ComplianceIssue> entities) {
        if ( entities == null ) {
            return null;
        }

        List<ComplianceIssueDto> list = new ArrayList<ComplianceIssueDto>( entities.size() );
        for ( ComplianceIssue complianceIssue : entities ) {
            list.add( toDto( complianceIssue ) );
        }

        return list;
    }

    @Override
    public ComplianceIssue toEntity(ComplianceIssueDto dto) {
        if ( dto == null ) {
            return null;
        }

        ComplianceIssue.ComplianceIssueBuilder complianceIssue = ComplianceIssue.builder();

        complianceIssue.category( dto.getCategory() );
        complianceIssue.description( dto.getDescription() );
        complianceIssue.dueDate( dto.getDueDate() );
        complianceIssue.id( dto.getId() );
        complianceIssue.overdueFlagged( dto.getOverdueFlagged() );
        complianceIssue.resolutionNote( dto.getResolutionNote() );
        complianceIssue.resolvedAt( dto.getResolvedAt() );
        complianceIssue.severity( dto.getSeverity() );
        complianceIssue.status( dto.getStatus() );
        complianceIssue.title( dto.getTitle() );

        return complianceIssue.build();
    }

    @Override
    public void updateEntity(ComplianceIssueDto dto, ComplianceIssue entity) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getCreatedAt() != null ) {
            entity.setCreatedAt( dto.getCreatedAt() );
        }
        if ( dto.getCategory() != null ) {
            entity.setCategory( dto.getCategory() );
        }
        if ( dto.getDescription() != null ) {
            entity.setDescription( dto.getDescription() );
        }
        if ( dto.getDueDate() != null ) {
            entity.setDueDate( dto.getDueDate() );
        }
        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getOverdueFlagged() != null ) {
            entity.setOverdueFlagged( dto.getOverdueFlagged() );
        }
        if ( dto.getResolutionNote() != null ) {
            entity.setResolutionNote( dto.getResolutionNote() );
        }
        if ( dto.getResolvedAt() != null ) {
            entity.setResolvedAt( dto.getResolvedAt() );
        }
        if ( dto.getSeverity() != null ) {
            entity.setSeverity( dto.getSeverity() );
        }
        if ( dto.getStatus() != null ) {
            entity.setStatus( dto.getStatus() );
        }
        if ( dto.getTitle() != null ) {
            entity.setTitle( dto.getTitle() );
        }
    }

    private Long entityAuditId(ComplianceIssue complianceIssue) {
        if ( complianceIssue == null ) {
            return null;
        }
        Audit audit = complianceIssue.getAudit();
        if ( audit == null ) {
            return null;
        }
        Long id = audit.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityAuditTitle(ComplianceIssue complianceIssue) {
        if ( complianceIssue == null ) {
            return null;
        }
        Audit audit = complianceIssue.getAudit();
        if ( audit == null ) {
            return null;
        }
        String title = audit.getTitle();
        if ( title == null ) {
            return null;
        }
        return title;
    }

    private Long entityOwnerId(ComplianceIssue complianceIssue) {
        if ( complianceIssue == null ) {
            return null;
        }
        User owner = complianceIssue.getOwner();
        if ( owner == null ) {
            return null;
        }
        Long id = owner.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long entityDepartmentId(ComplianceIssue complianceIssue) {
        if ( complianceIssue == null ) {
            return null;
        }
        Department department = complianceIssue.getDepartment();
        if ( department == null ) {
            return null;
        }
        Long id = department.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityDepartmentName(ComplianceIssue complianceIssue) {
        if ( complianceIssue == null ) {
            return null;
        }
        Department department = complianceIssue.getDepartment();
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
