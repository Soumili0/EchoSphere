package com.ecosphere.mapper;

import com.ecosphere.dto.ChallengeParticipationDto;
import com.ecosphere.entity.Challenge;
import com.ecosphere.entity.ChallengeParticipation;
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
public class ChallengeParticipationMapperImpl implements ChallengeParticipationMapper {

    @Override
    public ChallengeParticipationDto toDto(ChallengeParticipation entity) {
        if ( entity == null ) {
            return null;
        }

        ChallengeParticipationDto challengeParticipationDto = new ChallengeParticipationDto();

        challengeParticipationDto.setChallengeId( entityChallengeId( entity ) );
        challengeParticipationDto.setChallengeTitle( entityChallengeTitle( entity ) );
        challengeParticipationDto.setChallengeXpReward( entityChallengeXpReward( entity ) );
        challengeParticipationDto.setEmployeeId( entityEmployeeId( entity ) );
        challengeParticipationDto.setEmployeeAvatar( entityEmployeeAvatarUrl( entity ) );
        challengeParticipationDto.setApprovedById( entityApprovedById( entity ) );
        challengeParticipationDto.setApprovalStatus( entity.getApprovalStatus() );
        challengeParticipationDto.setApprovedAt( entity.getApprovedAt() );
        challengeParticipationDto.setCreatedAt( entity.getCreatedAt() );
        challengeParticipationDto.setId( entity.getId() );
        challengeParticipationDto.setProgress( entity.getProgress() );
        challengeParticipationDto.setProofFileName( entity.getProofFileName() );
        challengeParticipationDto.setProofUrl( entity.getProofUrl() );
        challengeParticipationDto.setRemarks( entity.getRemarks() );
        challengeParticipationDto.setSubmittedAt( entity.getSubmittedAt() );
        challengeParticipationDto.setXpAwarded( entity.getXpAwarded() );

        challengeParticipationDto.setEmployeeName( entity.getEmployee() != null ? entity.getEmployee().getFullName() : null );
        challengeParticipationDto.setApprovedByName( entity.getApprovedBy() != null ? entity.getApprovedBy().getFullName() : null );

        return challengeParticipationDto;
    }

    @Override
    public List<ChallengeParticipationDto> toDtoList(List<ChallengeParticipation> entities) {
        if ( entities == null ) {
            return null;
        }

        List<ChallengeParticipationDto> list = new ArrayList<ChallengeParticipationDto>( entities.size() );
        for ( ChallengeParticipation challengeParticipation : entities ) {
            list.add( toDto( challengeParticipation ) );
        }

        return list;
    }

    private Long entityChallengeId(ChallengeParticipation challengeParticipation) {
        if ( challengeParticipation == null ) {
            return null;
        }
        Challenge challenge = challengeParticipation.getChallenge();
        if ( challenge == null ) {
            return null;
        }
        Long id = challenge.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityChallengeTitle(ChallengeParticipation challengeParticipation) {
        if ( challengeParticipation == null ) {
            return null;
        }
        Challenge challenge = challengeParticipation.getChallenge();
        if ( challenge == null ) {
            return null;
        }
        String title = challenge.getTitle();
        if ( title == null ) {
            return null;
        }
        return title;
    }

    private Integer entityChallengeXpReward(ChallengeParticipation challengeParticipation) {
        if ( challengeParticipation == null ) {
            return null;
        }
        Challenge challenge = challengeParticipation.getChallenge();
        if ( challenge == null ) {
            return null;
        }
        Integer xpReward = challenge.getXpReward();
        if ( xpReward == null ) {
            return null;
        }
        return xpReward;
    }

    private Long entityEmployeeId(ChallengeParticipation challengeParticipation) {
        if ( challengeParticipation == null ) {
            return null;
        }
        User employee = challengeParticipation.getEmployee();
        if ( employee == null ) {
            return null;
        }
        Long id = employee.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String entityEmployeeAvatarUrl(ChallengeParticipation challengeParticipation) {
        if ( challengeParticipation == null ) {
            return null;
        }
        User employee = challengeParticipation.getEmployee();
        if ( employee == null ) {
            return null;
        }
        String avatarUrl = employee.getAvatarUrl();
        if ( avatarUrl == null ) {
            return null;
        }
        return avatarUrl;
    }

    private Long entityApprovedById(ChallengeParticipation challengeParticipation) {
        if ( challengeParticipation == null ) {
            return null;
        }
        User approvedBy = challengeParticipation.getApprovedBy();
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
