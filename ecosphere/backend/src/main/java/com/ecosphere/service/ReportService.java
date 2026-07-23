package com.ecosphere.service;

import com.ecosphere.entity.CarbonTransaction;
import com.ecosphere.repository.*;
import com.opencsv.CSVWriter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReportService {

    private final CarbonTransactionRepository carbonRepo;
    private final DepartmentScoreRepository scoreRepo;
    private final UserRepository userRepo;
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Transactional(readOnly = true)
    public byte[] generateEnvironmentalExcel(Long deptId, LocalDate from, LocalDate to) {
        var transactions = carbonRepo.search(deptId, from, to, null, Pageable.unpaged()).getContent();
        try (XSSFWorkbook wb = new XSSFWorkbook()) {
            Sheet sheet = wb.createSheet("Carbon Transactions");
            CellStyle hs = createHeaderStyle(wb);
            String[] headers = {"Reference No","Date","Source Type","Department",
                    "Emission Factor","Quantity","Unit","CO2e (kgCO2e)","Auto Calculated"};
            createHeaderRow(sheet, headers, hs);
            int r = 1;
            for (CarbonTransaction ct : transactions) {
                Row row = sheet.createRow(r++);
                row.createCell(0).setCellValue(ct.getReferenceNo());
                row.createCell(1).setCellValue(ct.getTransactionDate().format(FMT));
                row.createCell(2).setCellValue(ct.getSourceType().name());
                row.createCell(3).setCellValue(ct.getDepartment() != null ? ct.getDepartment().getName() : "");
                row.createCell(4).setCellValue(ct.getEmissionFactor() != null ? ct.getEmissionFactor().getName() : "");
                row.createCell(5).setCellValue(ct.getQuantity().doubleValue());
                row.createCell(6).setCellValue(ct.getUnit());
                row.createCell(7).setCellValue(ct.getEmissionValue().doubleValue());
                row.createCell(8).setCellValue(Boolean.TRUE.equals(ct.getAutoCalculated()) ? "Yes" : "No");
            }
            autoSizeColumns(sheet, headers.length);
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            wb.write(out);
            return out.toByteArray();
        } catch (Exception e) { throw new RuntimeException("Excel generation failed", e); }
    }

    @Transactional(readOnly = true)
    public byte[] generateEnvironmentalCsv(Long deptId, LocalDate from, LocalDate to) {
        var transactions = carbonRepo.search(deptId, from, to, null, Pageable.unpaged()).getContent();
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try (CSVWriter w = new CSVWriter(new OutputStreamWriter(out, StandardCharsets.UTF_8))) {
            w.writeNext(new String[]{"Reference No","Date","Source Type","Department",
                    "Emission Factor","Quantity","Unit","CO2e (kgCO2e)"});
            for (CarbonTransaction ct : transactions)
                w.writeNext(new String[]{
                        ct.getReferenceNo(), ct.getTransactionDate().format(FMT),
                        ct.getSourceType().name(),
                        ct.getDepartment() != null ? ct.getDepartment().getName() : "",
                        ct.getEmissionFactor() != null ? ct.getEmissionFactor().getName() : "",
                        ct.getQuantity().toString(), ct.getUnit(), ct.getEmissionValue().toString()
                });
        } catch (Exception e) { throw new RuntimeException("CSV generation failed", e); }
        return out.toByteArray();
    }

    @Transactional(readOnly = true)
    public byte[] generateDeptScoreExcel(int year) {
        var scores = scoreRepo.findRankingByYear(year);
        try (XSSFWorkbook wb = new XSSFWorkbook()) {
            Sheet sheet = wb.createSheet("Dept Scores " + year);
            CellStyle hs = createHeaderStyle(wb);
            String[] headers = {"Rank","Department","Env Score","Social Score","Gov Score","Total Score"};
            createHeaderRow(sheet, headers, hs);
            int rowNum = 1, rank = 1;
            for (var ds : scores) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(rank++);
                row.createCell(1).setCellValue(ds.getDepartment().getName());
                row.createCell(2).setCellValue(ds.getEnvironmentalScore().doubleValue());
                row.createCell(3).setCellValue(ds.getSocialScore().doubleValue());
                row.createCell(4).setCellValue(ds.getGovernanceScore().doubleValue());
                row.createCell(5).setCellValue(ds.getTotalScore().doubleValue());
            }
            autoSizeColumns(sheet, headers.length);
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            wb.write(out);
            return out.toByteArray();
        } catch (Exception e) { throw new RuntimeException("Excel generation failed", e); }
    }

    @Transactional(readOnly = true)
    public byte[] generateLeaderboardCsv() {
        var users = userRepo.findLeaderboard(Pageable.unpaged());
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try (CSVWriter w = new CSVWriter(new OutputStreamWriter(out, StandardCharsets.UTF_8))) {
            w.writeNext(new String[]{"Rank","Employee ID","Name","Department","XP Points","Redeemable Points"});
            int rank = 1;
            for (var u : users)
                w.writeNext(new String[]{
                        String.valueOf(rank++), u.getEmployeeId(), u.getFullName(),
                        u.getDepartment() != null ? u.getDepartment().getName() : "",
                        String.valueOf(u.getXpPoints()), String.valueOf(u.getRedeemablePoints())
                });
        } catch (Exception e) { throw new RuntimeException("CSV generation failed", e); }
        return out.toByteArray();
    }

    private CellStyle createHeaderStyle(Workbook wb) {
        CellStyle s = wb.createCellStyle();
        Font f = wb.createFont();
        f.setBold(true);
        s.setFont(f);
        s.setFillForegroundColor(IndexedColors.GREEN.getIndex());
        s.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        s.setBorderBottom(BorderStyle.THIN);
        return s;
    }

    private void createHeaderRow(Sheet sheet, String[] headers, CellStyle style) {
        Row row = sheet.createRow(0);
        for (int i = 0; i < headers.length; i++) {
            Cell c = row.createCell(i);
            c.setCellValue(headers[i]);
            c.setCellStyle(style);
        }
    }

    private void autoSizeColumns(Sheet sheet, int count) {
        for (int i = 0; i < count; i++) sheet.autoSizeColumn(i);
    }
}
