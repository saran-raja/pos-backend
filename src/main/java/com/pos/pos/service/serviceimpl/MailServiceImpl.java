package com.pos.pos.service.serviceimpl;

import com.pos.pos.service.MailService;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MailServiceImpl implements MailService {

    private final JavaMailSender mailSender;

    @Override
    public void sendInvite(String toEmail, String resetLink, String companyName) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setTo(toEmail);
            helper.setSubject("Set your password - POS Invite");
            helper.setText(
                    "<p>Hello,</p>" +
                            "<p>You have been invited to use the POS system by \"" + companyName + "\".</p>" +
                            "<p>Click the link below to set your password:</p>" +
                            "<p><a href=\"" + resetLink + "\">Set Password</a></p>" +
                            "<p>This link is valid for 24 hours.</p>", true);

            mailSender.send(message);
        } catch (MessagingException e) {
            throw new RuntimeException("Failed to send invite email", e);
        }
    }
}
