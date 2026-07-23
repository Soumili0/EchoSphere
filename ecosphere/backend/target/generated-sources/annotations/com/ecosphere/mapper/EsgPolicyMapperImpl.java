package com.ecosphere.mapper;

import com.ecosphere.dto.EsgPolicyDto;
import com.ecosphere.entity.EsgPolicy;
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
public class EsgPolicyMapperImpl implements EsgPolicyMapper {

    @Override
    public EsgPolicyDto toDto(EsgPolicy entity) {
        if ( entity == null ) {
            return null;
        }

        EsgPolicyDto esgPolicyDto = new EsgPolicyDto();

        esgPolicyDto.setOwnerId( entityOwnerId( entity ) );
        esgPolicyDto.setCategory( entity.getCategory() );
        esgPolicyDto.setCreatedAt( entity.getCreatedAt() );
        esgPolicyDto.setDescription( entity.getDescription() );
        esgPolicyDto.setDocumentUrl( entity.getDocumentUrl() );
        esgPolicyDto.setEffectiveDate( entity.getEffectiveDate() );
        esgPolicyDto.setExpiryDate( entity.getExpiryDate() );
        esgPolicyDto.setId( entity.getId() );
        esgPolicyDto.setMandatory( entity.getMandatory() );
        esgPolicyDto.setPolicyCode( entity.getPolicyCode() );
        esgPolicyDto.setReviewDate( entity.getReviewDate() );
        esgPolicyDto.setStatus( entity.getStatus() );
        esgPolicyDto.setTitle( entity.getTitle() );
        esgPolicyDto.setVersion( entity.getVersion() );

        esgPolicyDto.setOwnerName( entity.getOwner() != null ? entity.getOwner().getFullName() : null );

        return esgPolicyDto;
    }

    @Override
    public List<EsgPolicyDto> toDtoList(List<EsgPolicy> entities) {
        if ( entities == null ) {
            return null;
        }

        List<EsgPolicyDto> list = new ArrayList<EsgPolicyDto>( entities.size() );
        for ( EsgPolicy esgPolicy : entities ) {
            list.add( toDto( esgPolicy ) );
        }

        return list;
    }

    @Override
    public EsgPolicy toEntity(EsgPolicyDto dto) {
        if ( dto == null ) {
            return null;
        }

        EsgPolicy.EsgPolicyBuilder esgPolicy = EsgPolicy.builder();

        esgPolicy.category( dto.getCategory() );
        esgPolicy.description( dto.getDescription() );
        esgPolicy.documentUrl( dto.getDocumentUrl() );
        esgPolicy.effectiveDate( dto.getEffectiveDate() );
        esgPolicy.expiryDate( dto.getExpiryDate() );
        esgPolicy.id( dto.getId() );
        esgPolicy.mandatory( dto.getMandatory() );
        esgPolicy.policyCode( dto.getPolicyCode() );
        esgPolicy.reviewDate( dto.getReviewDate() );
        esgPolicy.status( dto.getStatus() );
        esgPolicy.title( dto.getTitle() );
        esgPolicy.version( dto.getVersion() );

        return esgPolicy.build();
    }

    @Override
    public void updateEntity(EsgPolicyDto dto, EsgPolicy entity) {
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
        if ( dto.getDocumentUrl() != null ) {
            entity.setDocumentUrl( dto.getDocumentUrl() );
        }
        if ( dto.getEffectiveDate() != null ) {
            entity.setEffectiveDate( dto.getEffectiveDate() );
        }
        if ( dto.getExpiryDate() != null ) {
            entity.setExpiryDate( dto.getExpiryDate() );
        }
        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getMandatory() != null ) {
            entity.setMandatory( dto.getMandatory() );
        }
        if ( dto.getPolicyCode() != null ) {
            entity.setPolicyCode( dto.getPolicyCode() );
        }
        if ( dto.getReviewDate() != null ) {
            entity.setReviewDate( dto.getReviewDate() );
        }
        if ( dto.getStatus() != null ) {
            entity.setStatus( dto.getStatus() );
        }
        if ( dto.getTitle() != null ) {
            entity.setTitle( dto.getTitle() );
        }
        if ( dto.getVersion() != null ) {
            entity.setVersion( dto.getVersion() );
        }
    }

    private Long entityOwnerId(EsgPolicy esgPolicy) {
        if ( esgPolicy == null ) {
            return null;
        }
        User owner = esgPolicy.getOwner();
        if ( owner == null ) {
            return null;
        }
        Long id = owner.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
