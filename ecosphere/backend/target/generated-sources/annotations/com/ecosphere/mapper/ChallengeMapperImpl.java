package com.ecosphere.mapper;

import com.ecosphere.dto.ChallengeDto;
import com.ecosphere.entity.Category;
import com.ecosphere.entity.Challenge;
import com.ecosphere.entity.Department;
import com.ecosphere.entity.User;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-24T01:55:00+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.46.100.v20260624-0231, environment: Java 21.0.11 (Eclipse Adoptium)"
)
@Component
public class ChallengeMapperImpl implements ChallengeMapper {

    @Override
    public ChallengeDto toDto(Challenge entity) {
        if ( entity == null ) {
            return null;
        }

        ChallengeDto challengeDto = new ChallengeDto();

        challengeDto.setCategoryId( entityCategoryId( entity ) );
        challengeDto.setCategoryName( entityCategoryName( entity ) );
        challengeDto.setDepartmentId( entityDepartmentId( entity ) );
        challengeDto.setDepartmentName( entityDepartmentName( entity ) );
        challengeDto.setCreatedByUserId( entityCreatedByUserId( entity ) );
        challengeDto.setCreatedAt( entity.getCreatedAt() );
        challengeDto.setDeadline( entity.getDeadline() );
        challengeDto.setDescription( entity.getDescription() );
        challengeDto.setDifficulty( entity.getDifficulty() );
        challengeDto.setEvidenceRequired( entity.getEvidenceRequired() );
        challengeDto.setId( entity.getId() );
        challengeDto.setStatus( entity.getStatus() );
        challengeDto.setTitle( entity.getTitle() );
        challengeDto.setXpReward( entity.getXpReward() );

        challengeDto.setCreatedByUserName( entity.getCreatedByUser() != null ? entity.getCreatedByUser().getFullName() : null );
        challengeDto.setParticipantCount( entity.getParticipations() != null ? entity.getParticipations().size() : 0 );

        return challengeDto;
    }

    @Override
    public List<ChallengeDto> toDtoList(List<Challenge> entities) {
        if ( entities == null ) {
            return null;
        }

        List<ChallengeDto> list = new ArrayList<ChallengeDto>( entities.size() );
        for ( Challenge challenge : entities ) {
            list.add( toDto( challenge ) );
        }

        return list;
    }

    @Override
    public Challenge toEntity(ChallengeDto dto) {
        if ( dto == null ) {
            return null;
        }

        Challenge.ChallengeBuilder challenge = Challenge.builder();

        challenge.deadline( dto.getDeadline() );
        challenge.description( dto.getDescription() );
        challenge.difficulty( dto.getDifficulty() );
        challenge.evidenceRequired( dto.getEvidenceRequired() );
        challenge.id( dto.getId() );
        challenge.status( dto.getStatus() );
        challenge.title( dto.getTitle() );
        challenge.xpReward( dto.getXpReward() );

        return challenge.build();
    }

    @Override
    public void updateEntity(ChallengeDto dto, Challenge entity) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getCreatedAt() != null ) {
            entity.setCreatedAt( dto.getCreatedAt() );
        }
        if ( dto.getDeadline() != null ) {
            entity.setDeadline( dto.getDeadline() );
        }
        if ( dto.getDescription() != null ) {
            entity.setDescription( dto.getDescription() );
        }
        if ( dto.getDifficulty() != null ) {
            entity.setDifficulty( dto.getDifficulty() );
        }
        if ( dto.getEvidenceRequired() != null ) {
            entity.setEvidenceRequired( dto.getEvidenceRequired() );
        }
        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getStatus() != null ) {
            entity.setStatus( dto.getStatus() );
        }
        if ( dto.getTitle() != null ) {
            entity.setTitle( dto.getTitle() );
        }
        if ( dto.getXpReward() != null ) {
            entity.setXpReward( dto.getXpReward() );
        }
    }

    private Long entityCategoryId(Challenge challenge) {
        if ( challenge == null ) {
            return null;
        }
        Category category = challenge.getCategory();
        if ( category == null ) {
            return null;
        }
        Long id = category.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityCategoryName(Challenge challenge) {
        if ( challenge == null ) {
            return null;
        }
        Category category = challenge.getCategory();
        if ( category == null ) {
            return null;
        }
        String name = category.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }

    private Long entityDepartmentId(Challenge challenge) {
        if ( challenge == null ) {
            return null;
        }
        Department department = challenge.getDepartment();
        if ( department == null ) {
            return null;
        }
        Long id = department.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityDepartmentName(Challenge challenge) {
        if ( challenge == null ) {
            return null;
        }
        Department department = challenge.getDepartment();
        if ( department == null ) {
            return null;
        }
        String name = department.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }

    private Long entityCreatedByUserId(Challenge challenge) {
        if ( challenge == null ) {
            return null;
        }
        User createdByUser = challenge.getCreatedByUser();
        if ( createdByUser == null ) {
            return null;
        }
        Long id = createdByUser.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
