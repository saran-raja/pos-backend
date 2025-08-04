package com.pos.pos.utility;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender javaMailSender;

    @Value("${spring.mail.username}")
    private String defaultSender;

    public void sendWelcomeEmail(String to, String companyName, String companyCode) {
        try {
            String htmlContent = loadHtmlTemplate(companyName, companyCode);

            MimeMessage message = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setFrom(defaultSender);
            helper.setTo(to);
            helper.setSubject("Welcome to Our Platform");
            helper.setText(htmlContent, true);

            CompletableFuture.runAsync(() -> javaMailSender.send(message));

        } catch (MessagingException | IOException e) {
            e.printStackTrace();
        }
    }

    private String loadHtmlTemplate(String companyName, String companyCode) throws IOException {
        ClassPathResource resource = new ClassPathResource("templates/email/sendOnboardEmail.html");
        byte[] bytes = resource.getInputStream().readAllBytes();
        String content = new String(bytes, StandardCharsets.UTF_8);
        return content
                .replace("{{companyName}}", companyName)
                .replace("{{companyCode}}", companyCode);
    }
}
