package za.co.fnb.host2host.service;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import za.co.fnb.host2host.integration.mail.EmailClient;
import za.co.fnb.host2host.integration.mail.SendEmailRequest;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final EmailClient emailClient;

    @Async
    public void sendInstitutionCredentials(String toEmail, String username, String password, String apiKey) {
        SendEmailRequest dto = SendEmailRequest.builder()
                .toEmail(toEmail)
                .subject("Your Institution Access Credentials")
                .body("""
                        Your institution access credentials are as follows:<br><br>\
                        Username: <strong>%s</strong><br>\
                        Password: <strong>%s</strong><br>\
                        API Key: <strong>%s</strong><br><br>\
                        For security purposes, please update your password upon your first login.<br><br>\
                        Please keep these credentials secure and do not share them.<br><br>\
                        
                        Kindly contact support if you have any questions or need assistance. <br><br>
                        
                        If you did not request these credentials, please ignore this email and contact support immediately.
                        """.formatted(username, password, apiKey))
                .build();
        emailClient.sendMessage(dto);
    }
}
