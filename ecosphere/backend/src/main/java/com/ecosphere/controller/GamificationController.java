package com.ecosphere.controller;

import com.ecosphere.common.response.ApiResponse;
import com.ecosphere.common.response.PageResponse;
import com.ecosphere.dto.*;
import com.ecosphere.entity.*;
import com.ecosphere.security.SecurityUtils;
import com.ecosphere.service.*;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/gamification")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Gamification", description = "Challenges, badges, rewards and XP")
public class GamificationController {

    private final GamificationService gamificationService;
    private final BadgeService badgeService;

    // Challenges
    @GetMapping("/challenges")
    public ResponseEntity<ApiResponse<PageResponse<ChallengeDto>>> listChallenges(
            @RequestParam(required = false) Challenge.Status status,
            @RequestParam(required = false) Long departmentId,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        var result = gamificationService.searchChallenges(status, departmentId, categoryId, keyword,
                PageRequest.of(page, size, Sort.by("createdAt").descending()));
        return ResponseEntity.ok(ApiResponse.success(PageResponse.of(result)));
    }

    @GetMapping("/challenges/{id}")
    public ResponseEntity<ApiResponse<ChallengeDto>> getChallenge(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(gamificationService.findChallengeById(id)));
    }

    @PostMapping("/challenges")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER')")
    public ResponseEntity<ApiResponse<ChallengeDto>> createChallenge(@Valid @RequestBody ChallengeDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Created", gamificationService.createChallenge(dto)));
    }

    @PutMapping("/challenges/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER')")
    public ResponseEntity<ApiResponse<ChallengeDto>> updateChallenge(
            @PathVariable Long id, @Valid @RequestBody ChallengeDto dto) {
        return ResponseEntity.ok(ApiResponse.success("Updated", gamificationService.updateChallenge(id, dto)));
    }

    @PatchMapping("/challenges/{id}/status")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER')")
    public ResponseEntity<ApiResponse<ChallengeDto>> updateChallengeStatus(
            @PathVariable Long id, @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(ApiResponse.success("Status updated",
                gamificationService.updateChallengeStatus(id, Challenge.Status.valueOf(body.get("status")))));
    }

    @DeleteMapping("/challenges/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteChallenge(@PathVariable Long id) {
        gamificationService.deleteChallenge(id);
        return ResponseEntity.ok(ApiResponse.success("Deleted"));
    }

    // Challenge Participations
    @GetMapping("/challenge-participations")
    public ResponseEntity<ApiResponse<PageResponse<ChallengeParticipationDto>>> listParticipations(
            @RequestParam(required = false) Long employeeId,
            @RequestParam(required = false) Long challengeId,
            @RequestParam(required = false) ChallengeParticipation.ApprovalStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        var result = gamificationService.searchParticipations(employeeId, challengeId, status,
                PageRequest.of(page, size, Sort.by("createdAt").descending()));
        return ResponseEntity.ok(ApiResponse.success(PageResponse.of(result)));
    }

    @PostMapping(value = "/challenges/{id}/join",
            consumes = {MediaType.MULTIPART_FORM_DATA_VALUE, MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<ApiResponse<ChallengeParticipationDto>> joinChallenge(
            @PathVariable Long id, @RequestParam(required = false) MultipartFile proof) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success("Joined",
                gamificationService.joinChallenge(id, SecurityUtils.getCurrentUserId(), proof)));
    }

    @PatchMapping("/challenge-participations/{id}/approve")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER')")
    public ResponseEntity<ApiResponse<ChallengeParticipationDto>> approveParticipation(
            @PathVariable Long id, @RequestBody Map<String, Object> body) {
        boolean approved = Boolean.parseBoolean(body.get("approved").toString());
        String remarks = body.containsKey("remarks") ? body.get("remarks").toString() : null;
        return ResponseEntity.ok(ApiResponse.success("Processed",
                gamificationService.approveParticipation(id, approved, remarks)));
    }

    // Badges
    @GetMapping("/badges")
    public ResponseEntity<ApiResponse<List<BadgeDto>>> listBadges() {
        return ResponseEntity.ok(ApiResponse.success(badgeService.findAll()));
    }

    @GetMapping("/badges/{id}")
    public ResponseEntity<ApiResponse<BadgeDto>> getBadge(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(badgeService.findById(id)));
    }

    @PostMapping("/badges")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER')")
    public ResponseEntity<ApiResponse<BadgeDto>> createBadge(@Valid @RequestBody BadgeDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Created", badgeService.create(dto)));
    }

    @PutMapping("/badges/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER')")
    public ResponseEntity<ApiResponse<BadgeDto>> updateBadge(
            @PathVariable Long id, @Valid @RequestBody BadgeDto dto) {
        return ResponseEntity.ok(ApiResponse.success("Updated", badgeService.update(id, dto)));
    }

    @DeleteMapping("/badges/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteBadge(@PathVariable Long id) {
        badgeService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Deleted"));
    }

    @GetMapping("/my-badges")
    public ResponseEntity<ApiResponse<List<EmployeeBadgeDto>>> getMyBadges() {
        return ResponseEntity.ok(ApiResponse.success(
                badgeService.getEmployeeBadges(SecurityUtils.getCurrentUserId())));
    }

    @GetMapping("/employees/{empId}/badges")
    public ResponseEntity<ApiResponse<List<EmployeeBadgeDto>>> getEmployeeBadges(@PathVariable Long empId) {
        return ResponseEntity.ok(ApiResponse.success(badgeService.getEmployeeBadges(empId)));
    }

    @PostMapping("/employees/{empId}/badges/{badgeId}/award")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER')")
    public ResponseEntity<ApiResponse<EmployeeBadgeDto>> awardBadge(
            @PathVariable Long empId, @PathVariable Long badgeId) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Awarded", badgeService.awardManually(empId, badgeId)));
    }

    // Rewards
    @GetMapping("/rewards")
    public ResponseEntity<ApiResponse<PageResponse<RewardDto>>> listRewards(
            @RequestParam(required = false) Reward.Status status,
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        var result = gamificationService.searchRewards(status, keyword,
                PageRequest.of(page, size, Sort.by("pointsRequired").ascending()));
        return ResponseEntity.ok(ApiResponse.success(PageResponse.of(result)));
    }

    @GetMapping("/rewards/{id}")
    public ResponseEntity<ApiResponse<RewardDto>> getReward(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(gamificationService.findRewardById(id)));
    }

    @PostMapping("/rewards")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<ApiResponse<RewardDto>> createReward(@Valid @RequestBody RewardDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Created", gamificationService.createReward(dto)));
    }

    @PutMapping("/rewards/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<ApiResponse<RewardDto>> updateReward(
            @PathVariable Long id, @Valid @RequestBody RewardDto dto) {
        return ResponseEntity.ok(ApiResponse.success("Updated", gamificationService.updateReward(id, dto)));
    }

    @DeleteMapping("/rewards/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteReward(@PathVariable Long id) {
        gamificationService.deleteReward(id);
        return ResponseEntity.ok(ApiResponse.success("Deleted"));
    }

    @PostMapping("/rewards/{id}/redeem")
    public ResponseEntity<ApiResponse<RewardRedemptionDto>> redeemReward(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success("Redeemed",
                gamificationService.redeemReward(id, SecurityUtils.getCurrentUserId())));
    }

    @GetMapping("/redemptions")
    public ResponseEntity<ApiResponse<PageResponse<RewardRedemptionDto>>> listRedemptions(
            @RequestParam(required = false) Long employeeId,
            @RequestParam(required = false) RewardRedemption.Status status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        var result = gamificationService.searchRedemptions(employeeId, status,
                PageRequest.of(page, size, Sort.by("redeemedAt").descending()));
        return ResponseEntity.ok(ApiResponse.success(PageResponse.of(result)));
    }

    @PatchMapping("/redemptions/{id}/fulfill")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<ApiResponse<RewardRedemptionDto>> fulfillRedemption(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success("Fulfilled",
                gamificationService.fulfillRedemption(id)));
    }
}
