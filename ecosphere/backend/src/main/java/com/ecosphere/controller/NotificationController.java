package com.ecosphere.controller;

import com.ecosphere.common.response.ApiResponse;
import com.ecosphere.common.response.PageResponse;
import com.ecosphere.dto.NotificationDto;
import com.ecosphere.entity.NotificationSetting;
import com.ecosphere.mapper.NotificationMapper;
import com.ecosphere.security.SecurityUtils;
import com.ecosphere.service.NotificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Notifications", description = "In-app notifications and settings")
public class NotificationController {

    private final NotificationService notificationService;
    private final NotificationMapper notificationMapper;

    @GetMapping
    @Operation(summary = "Get current user notifications")
    public ResponseEntity<ApiResponse<PageResponse<NotificationDto>>> getNotifications(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        var result = notificationService.getNotifications(
                SecurityUtils.getCurrentUserId(),
                PageRequest.of(page, size, Sort.by("createdAt").descending()));
        var mapped = result.getContent().stream().map(notificationMapper::toDto).toList();
        var pageResp = PageResponse.<NotificationDto>builder()
                .content(mapped).page(result.getPage()).size(result.getSize())
                .totalElements(result.getTotalElements()).totalPages(result.getTotalPages())
                .first(result.isFirst()).last(result.isLast()).build();
        return ResponseEntity.ok(ApiResponse.success(pageResp));
    }

    @GetMapping("/unread-count")
    public ResponseEntity<ApiResponse<Map<String, Long>>> getUnreadCount() {
        long count = notificationService.getUnreadCount(SecurityUtils.getCurrentUserId());
        return ResponseEntity.ok(ApiResponse.success(Map.of("unreadCount", count)));
    }

    @PatchMapping("/{id}/read")
    public ResponseEntity<ApiResponse<Void>> markAsRead(@PathVariable Long id) {
        notificationService.markAsRead(id, SecurityUtils.getCurrentUserId());
        return ResponseEntity.ok(ApiResponse.success("Marked as read"));
    }

    @PatchMapping("/read-all")
    public ResponseEntity<ApiResponse<Void>> markAllAsRead() {
        notificationService.markAllAsRead(SecurityUtils.getCurrentUserId());
        return ResponseEntity.ok(ApiResponse.success("All marked as read"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteNotification(@PathVariable Long id) {
        notificationService.delete(id, SecurityUtils.getCurrentUserId());
        return ResponseEntity.ok(ApiResponse.success("Deleted"));
    }

    @GetMapping("/settings")
    public ResponseEntity<ApiResponse<NotificationSetting>> getSettings() {
        return ResponseEntity.ok(ApiResponse.success(
                notificationService.getSettings(SecurityUtils.getCurrentUserId())));
    }

    @PutMapping("/settings")
    public ResponseEntity<ApiResponse<NotificationSetting>> updateSettings(
            @RequestBody NotificationSetting settings) {
        return ResponseEntity.ok(ApiResponse.success("Updated",
                notificationService.updateSettings(SecurityUtils.getCurrentUserId(), settings)));
    }
}
