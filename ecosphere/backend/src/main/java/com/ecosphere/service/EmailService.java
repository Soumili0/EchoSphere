package com.ecosphere.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import jakarta.mail.internet.MimeMessage;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;

    @Value("${spring.mail.username}")
    private String fromEmail;

    @Value("${app.frontend-url}")
    private String frontendUrl;

    @Value("${app.name}")
    private String appName;

    @Async
    public void sendPasswordResetEmail(String toEmail, String name, String token) {
        try {
            Context ctx = new Context();
            ctx.setVariable("name", name);
            ctx.setVariable("resetLink", frontendUrl + "/reset-password?token=" + token);
            ctx.setVariable("appName", appName);
            ctx.setVariable("expiryHours", 1);

            String html = templateEngine.process("email/password-reset", ctx);
            sendHtmlEmail(toEmail, appName + " - Password Reset Request", html);
        } catch (Exception e) {
            log.error("Failed to send password reset email to {}: {}", toEmail, e.getMessage());
        }
    }

    @Async
    public void sendBadgeUnlockEmail(String toEmail, String name, String badgeName) {
        try {
            Context ctx = new Context();
            ctx.setVariable("name", name);
            ctx.setVariable("badgeName", badgeName);
            ctx.setVariable("dashboardLink", frontendUrl + "/gamification/badges");
            ctx.setVariable("appName", appName);

            String html = templateEngine.process("email/badge-unlock", ctx);
            sendHtmlEmail(toEmail, appName + " - New Badge Unlocked!", html);
        } catch (Exception e) {
            log.error("Failed to send badge email to {}: {}", toEmail, e.getMessage());
        }
    }

    @Async
    public void sendCsrApprovalEmail(String toEmail, String name, String activityTitle, boolean approved) {
        try {
            Context ctx = new Context();
            ctx.setVariable("name", name);
            ctx.setVariable("activityTitle", activityTitle);
            ctx.setVariable("approved", approved);
            ctx.setVariable("dashboardLink", frontendUrl + "/social/my-participations");
            ctx.setVariable("appName", appName);

            String html = templateEngine.process("email/csr-approval", ctx);
            String subject = approved
                    ? appName + " - CSR Participation Approved"
                    : appName + " - CSR Participation Rejected";
            sendHtmlEmail(toEmail, subject, html);
        } catch (Exception e) {
            log.error("Failed to send CSR approval email to {}: {}", toEmail, e.getMessage());
        }
    }

    @Async
    public void sendChallengeApprovalEmail(String toEmail, String name, String challengeTitle, boolean approved) {
        try {
            Context ctx = new Context();
            ctx.setVariable("name", name);
            ctx.setVariable("challengeTitle", challengeTitle);
            ctx.setVariable("approved", approved);
            ctx.setVariable("dashboardLink", frontendUrl + "/gamification/my-challenges");
            ctx.setVariable("appName", appName);

            String html = templateEngine.process("email/challenge-approval", ctx);
            String subject = approved
                    ? appName + " - Challenge Submission Approved"
                    : appName + " - Challenge Submission Rejected";
            sendHtmlEmail(toEmail, subject, html);
        } catch (Exception e) {
            log.error("Failed to send challenge approval email to {}: {}", toEmail, e.getMessage());
        }
    }

    @Async
    public void sendPolicyReminderEmail(String toEmail, String name, String policyTitle, String policyCode) {
        try {
            Context ctx = new Context();
            ctx.setVariable("name", name);
            ctx.setVariable("policyTitle", policyTitle);
            ctx.setVariable("policyCode", policyCode);
            ctx.setVariable("ackLink", frontendUrl + "/governance/policies");
            ctx.setVariable("appName", appName);

            String html = templateEngine.process("email/policy-reminder", ctx);
            sendHtmlEmail(toEmail, appName + " - Policy Acknowledgement Required", html);
        } catch (Exception e) {
            log.error("Failed to send policy reminder email to {}: {}", toEmail, e.getMessage());
        }
    }

    @Async
    public void sendComplianceIssueEmail(String toEmail, String name, String issueTitle, String severity) {
        try {
            Context ctx = new Context();
            ctx.setVariable("name", name);
            ctx.setVariable("issueTitle", issueTitle);
            ctx.setVariable("severity", severity);
            ctx.setVariable("dashboardLink", frontendUrl + "/governance/compliance");
            ctx.setVariable("appName", appName);

            String html = templateEngine.process("email/compliance-issue", ctx);
            sendHtmlEmail(toEmail, appName + " - New Compliance Issue Assigned", html);
        } catch (Exception e) {
            log.error("Failed to send compliance issue email to {}: {}", toEmail, e.getMessage());
        }
    }

    private void sendHtmlEmail(String to, String subject, String html) throws Exception {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
        helper.setFrom(fromEmail);
        helper.setTo(to);
        helper.setSubject(subject);
        helper.setText(html, true);
        mailSender.send(message);
        log.debug("Email sent to {}: {}", to, subject);
    }
}
