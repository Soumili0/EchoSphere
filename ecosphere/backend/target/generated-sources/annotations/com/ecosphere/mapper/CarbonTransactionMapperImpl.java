package com.ecosphere.mapper;

import com.ecosphere.dto.CarbonTransactionDto;
import com.ecosphere.entity.CarbonTransaction;
import com.ecosphere.entity.Department;
import com.ecosphere.entity.EmissionFactor;
import com.ecosphere.entity.Product;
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
public class CarbonTransactionMapperImpl implements CarbonTransactionMapper {

    @Override
    public CarbonTransactionDto toDto(CarbonTransaction entity) {
        if ( entity == null ) {
            return null;
        }

        CarbonTransactionDto carbonTransactionDto = new CarbonTransactionDto();

        carbonTransactionDto.setDepartmentId( entityDepartmentId( entity ) );
        carbonTransactionDto.setDepartmentName( entityDepartmentName( entity ) );
        carbonTransactionDto.setEmissionFactorId( entityEmissionFactorId( entity ) );
        carbonTransactionDto.setEmissionFactorName( entityEmissionFactorName( entity ) );
        carbonTransactionDto.setProductId( entityProductId( entity ) );
        carbonTransactionDto.setProductName( entityProductName( entity ) );
        carbonTransactionDto.setAutoCalculated( entity.getAutoCalculated() );
        carbonTransactionDto.setCo2Unit( entity.getCo2Unit() );
        carbonTransactionDto.setCreatedAt( entity.getCreatedAt() );
        carbonTransactionDto.setEmissionValue( entity.getEmissionValue() );
        carbonTransactionDto.setId( entity.getId() );
        carbonTransactionDto.setNotes( entity.getNotes() );
        carbonTransactionDto.setQuantity( entity.getQuantity() );
        carbonTransactionDto.setReferenceNo( entity.getReferenceNo() );
        carbonTransactionDto.setSourceRefId( entity.getSourceRefId() );
        carbonTransactionDto.setSourceType( entity.getSourceType() );
        carbonTransactionDto.setTransactionDate( entity.getTransactionDate() );
        carbonTransactionDto.setUnit( entity.getUnit() );

        return carbonTransactionDto;
    }

    @Override
    public List<CarbonTransactionDto> toDtoList(List<CarbonTransaction> entities) {
        if ( entities == null ) {
            return null;
        }

        List<CarbonTransactionDto> list = new ArrayList<CarbonTransactionDto>( entities.size() );
        for ( CarbonTransaction carbonTransaction : entities ) {
            list.add( toDto( carbonTransaction ) );
        }

        return list;
    }

    @Override
    public CarbonTransaction toEntity(CarbonTransactionDto dto) {
        if ( dto == null ) {
            return null;
        }

        CarbonTransaction.CarbonTransactionBuilder carbonTransaction = CarbonTransaction.builder();

        carbonTransaction.autoCalculated( dto.getAutoCalculated() );
        carbonTransaction.co2Unit( dto.getCo2Unit() );
        carbonTransaction.emissionValue( dto.getEmissionValue() );
        carbonTransaction.id( dto.getId() );
        carbonTransaction.notes( dto.getNotes() );
        carbonTransaction.quantity( dto.getQuantity() );
        carbonTransaction.referenceNo( dto.getReferenceNo() );
        carbonTransaction.sourceRefId( dto.getSourceRefId() );
        carbonTransaction.sourceType( dto.getSourceType() );
        carbonTransaction.transactionDate( dto.getTransactionDate() );
        carbonTransaction.unit( dto.getUnit() );

        return carbonTransaction.build();
    }

    private Long entityDepartmentId(CarbonTransaction carbonTransaction) {
        if ( carbonTransaction == null ) {
            return null;
        }
        Department department = carbonTransaction.getDepartment();
        if ( department == null ) {
            return null;
        }
        Long id = department.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityDepartmentName(CarbonTransaction carbonTransaction) {
        if ( carbonTransaction == null ) {
            return null;
        }
        Department department = carbonTransaction.getDepartment();
        if ( department == null ) {
            return null;
        }
        String name = department.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }

    private Long entityEmissionFactorId(CarbonTransaction carbonTransaction) {
        if ( carbonTransaction == null ) {
            return null;
        }
        EmissionFactor emissionFactor = carbonTransaction.getEmissionFactor();
        if ( emissionFactor == null ) {
            return null;
        }
        Long id = emissionFactor.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityEmissionFactorName(CarbonTransaction carbonTransaction) {
        if ( carbonTransaction == null ) {
            return null;
        }
        EmissionFactor emissionFactor = carbonTransaction.getEmissionFactor();
        if ( emissionFactor == null ) {
            return null;
        }
        String name = emissionFactor.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }

    private Long entityProductId(CarbonTransaction carbonTransaction) {
        if ( carbonTransaction == null ) {
            return null;
        }
        Product product = carbonTransaction.getProduct();
        if ( product == null ) {
            return null;
        }
        Long id = product.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityProductName(CarbonTransaction carbonTransaction) {
        if ( carbonTransaction == null ) {
            return null;
        }
        Product product = carbonTransaction.getProduct();
        if ( product == null ) {
            return null;
        }
        String name = product.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }
}
