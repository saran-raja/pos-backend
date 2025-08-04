package com.pos.pos.service;

public interface MailService {
    void sendInvite(String toEmail, String resetLink, String companyName);
}
