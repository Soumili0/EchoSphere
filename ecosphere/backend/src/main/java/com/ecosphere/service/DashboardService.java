package com.ecosphere.service;

import com.ecosphere.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.*;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final CarbonTransactionRepository carbonRepo;
    private final CsrActivityRepository csrRepo;
    private final ChallengeRepository challengeRepo;
    private final ComplianceIssueRepository issueRepo;
    private final DepartmentScoreRepository scoreRepo;
    private final UserRepository userRepo;

    @Transactional(readOnly = true)
    public Map<String, Object> getOverviewStats() {
        LocalDate yearStart = LocalDate.now().withDayOfYear(1);
        LocalDate today = LocalDate.now();
        int year = today.getYear();
        int month = today.getMonthValue();

        Map<String, Object> stats = new LinkedHashMap<>();

        var totalEmissions = carbonRepo.sumAllEmissions(yearStart, today);
        stats.put("totalEmissionsYTD", totalEmissions != null ? totalEmissions : 0);

        var openIssues = issueRepo.search(
                com.ecosphere.entity.ComplianceIssue.Status.OPEN, null, null, null,
                PageRequest.of(0, 1));
        stats.put("openComplianceIssues", openIssues.getTotalElements());

        var activeChallenges = challengeRepo.findActiveChallenges(today);
        stats.put("activeChallenges", activeChallenges.size());

        var topDepts = scoreRepo.findLeaderboard(year, month);
        stats.put("departmentLeaderboard", topDepts.stream().limit(5).toList());

        var topEmployees = userRepo.findLeaderboard(PageRequest.of(0, 5));
        stats.put("xpLeaderboard", topEmployees.stream()
                .map(u -> Map.of(
                        "id", u.getId(),
                        "name", u.getFullName(),
                        "xp", u.getXpPoints(),
                        "dept", u.getDepartment() != null ? u.getDepartment().getName() : ""))
                .toList());

        return stats;
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getEnvironmentalStats(Long deptId, int year) {
        Map<String, Object> stats = new LinkedHashMap<>();
        LocalDate from = LocalDate.of(year, 1, 1);
        LocalDate to = LocalDate.of(year, 12, 31);
        if (deptId != null) {
            stats.put("monthlyEmissions", carbonRepo.monthlyEmissionsByDept(deptId));
            stats.put("totalYearEmissions", carbonRepo.sumEmissionsByDeptAndDateRange(deptId, from, to));
        } else {
            stats.put("totalYearEmissions", carbonRepo.sumAllEmissions(from, to));
        }
        return stats;
    }

    @Transactional(readOnly = true)
    public List<Map<String, Object>> getDepartmentScores(int year) {
        var ranking = scoreRepo.findRankingByYear(year);
        List<Map<String, Object>> result = new ArrayList<>();
        for (int i = 0; i < ranking.size(); i++) {
            var ds = ranking.get(i);
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("rank", i + 1);
            m.put("departmentId", ds.getDepartment().getId());
            m.put("departmentName", ds.getDepartment().getName());
            m.put("environmentalScore", ds.getEnvironmentalScore());
            m.put("socialScore", ds.getSocialScore());
            m.put("governanceScore", ds.getGovernanceScore());
            m.put("totalScore", ds.getTotalScore());
            result.add(m);
        }
        return result;
    }
}
