package za.co.fnb.host2host.integration.mail;

import io.netty.handler.ssl.SslContext;
import io.netty.handler.ssl.SslContextBuilder;
import io.netty.handler.ssl.util.InsecureTrustManagerFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.client.MultipartBodyBuilder;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;
import za.co.fnb.host2host.integration.mail.dto.EmailSendDTO;

import javax.net.ssl.SSLException;

@Slf4j
@Service
public class EmailClient {

    private final WebClient webClient;

    @Value("${mail.app.sent-from}")
    private String sentFrom;
    @Value("${mail.server.client-key}")
    private String mailServerClientKey;

    public EmailClient(
            @Value("${mail.client.server.baseurl}")
            String clientBaseUrl
    ) throws SSLException {
        SslContext sslContext = SslContextBuilder.forClient()
                .trustManager(InsecureTrustManagerFactory.INSTANCE)
                .build();

        HttpClient httpClient = HttpClient.create()
                .secure(sslContextSpec -> sslContextSpec.sslContext(sslContext));

        this.webClient = WebClient.builder()
                .clientConnector(new ReactorClientHttpConnector(httpClient))
                .baseUrl(clientBaseUrl)
                .build();

    }

    public void sendMessage(EmailSendDTO data) {

        data.setFromEmail(sentFrom);
        data.setClientKey(mailServerClientKey);

        log.info("Sending email to {}",data.getToEmail());

        MultipartBodyBuilder builder = new MultipartBodyBuilder();
        builder.part("clientKey",data.getClientKey());
        builder.part("fromEmail", data.getFromEmail());
        builder.part("toEmail", data.getToEmail());
        builder.part("subject", data.getSubject());
        builder.part("body", data.getBody());

        webClient.post()
                .uri(uriBuilder -> uriBuilder
                        .path("/send-message")
//                        .queryParam("useBrandedTemplate",true)
                        .build()
                )
                .contentType(MediaType.MULTIPART_FORM_DATA)
                .body(BodyInserters.fromMultipartData(builder.build()))
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }

    private void sendApprovalMessageEmail(EmailSendDTO data,String approvalRequestId) {

        data.setFromEmail(sentFrom);

        log.info("Sending approval email to {}",data.getToEmail());

        MultipartBodyBuilder builder = new MultipartBodyBuilder();
        builder.part("clientKey",data.getClientKey());
        builder.part("approvalRequestId",approvalRequestId);
        builder.part("fromEmail", data.getFromEmail());
        builder.part("toEmail", data.getToEmail());
        builder.part("subject", data.getSubject());
        builder.part("body", data.getBody());

        webClient.post()
                .uri("/send-approval-message")
                .contentType(MediaType.MULTIPART_FORM_DATA)
                .body(BodyInserters.fromMultipartData(builder.build()))
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }

}
