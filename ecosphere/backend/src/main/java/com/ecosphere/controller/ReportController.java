package com.ecosphere.controller;

import com.ecosphere.service.ReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/reports")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','ESG_MANAGER','AUDITOR')")
@Tag(name = "Reports", description = "Export reports as Excel or CSV")
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/environmental/excel")
    @Operation(summary = "Download environmental report as Excel")
    public ResponseEntity<byte[]> downloadEnvironmentalExcel(
            @RequestParam(required = false) Long departmentId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        if (from == null) from = LocalDate.now().withDayOfYear(1);
        if (to == null) to = LocalDate.now();
        byte[] data = reportService.generateEnvironmentalExcel(departmentId, from, to);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=environmental-report.xlsx")
                .contentType(MediaType.parseMediaType(
                        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(data);
    }

    @GetMapping("/environmental/csv")
    @Operation(summary = "Download environmental report as CSV")
    public ResponseEntity<byte[]> downloadEnvironmentalCsv(
            @RequestParam(required = false) Long departmentId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        if (from == null) from = LocalDate.now().withDayOfYear(1);
        if (to == null) to = LocalDate.now();
        byte[] data = reportService.generateEnvironmentalCsv(departmentId, from, to);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=environmental-report.csv")
                .contentType(MediaType.parseMediaType("text/csv; charset=UTF-8"))
                .body(data);
    }

    @GetMapping("/department-scores/excel")
    @Operation(summary = "Download department ESG scores as Excel")
    public ResponseEntity<byte[]> downloadDeptScoresExcel(@RequestParam(defaultValue = "0") int year) {
        int y = year == 0 ? LocalDate.now().getYear() : year;
        byte[] data = reportService.generateDeptScoreExcel(y);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=dept-scores-" + y + ".xlsx")
                .contentType(MediaType.parseMediaType(
                        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(data);
    }

    @GetMapping("/leaderboard/csv")
    @Operation(summary = "Download XP leaderboard as CSV")
    public ResponseEntity<byte[]> downloadLeaderboardCsv() {
        byte[] data = reportService.generateLeaderboardCsv();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=leaderboard.csv")
                .contentType(MediaType.parseMediaType("text/csv; charset=UTF-8"))
                .body(data);
    }
}
