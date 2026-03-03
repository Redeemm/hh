package za.co.fnb.host2host.integration.mail;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SendEmailRequest implements Serializable {

    private String clientKey;
    private String toEmail;
    private String fromEmail;
    private String subject;
    private String body;
}
