package za.co.fnb.host2host.integration.pep.createpaymentorder.apiconnector;

import io.netty.handler.ssl.SslContext;
import io.netty.handler.ssl.SslContextBuilder;
import io.netty.handler.ssl.util.InsecureTrustManagerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;
import za.co.fnb.host2host.integration.pep.enums.HeaderVariableEnum;

import javax.net.ssl.SSLException;
import java.util.UUID;

@Configuration
public class CreatePaymentOrderApiConnector {

    private final WebClient webClient;

    public CreatePaymentOrderApiConnector(
            @Value("${pep.consumer.iris.create.payment.order.uri}") String url
    ) throws SSLException {

        SslContext sslContext = SslContextBuilder.forClient()
                .trustManager(InsecureTrustManagerFactory.INSTANCE)
                .build();

        this.webClient = WebClient.builder()
                .baseUrl(url)
                .build();
    }

    public HttpHeaders getHeaders(String auth) {
        HttpHeaders headers = new HttpHeaders();
        headers.set(HeaderVariableEnum.REQUEST_ID.getName(), UUID.randomUUID().toString());
        headers.set(HeaderVariableEnum.CORRELATION_ID.getName(), UUID.randomUUID().toString());
        headers.set(HeaderVariableEnum.X_IDEMPOTENCY_KEY.getName(), UUID.randomUUID().toString());
        headers.set(HeaderVariableEnum.X_B3_TRACEID.getName(), UUID.randomUUID().toString());
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set( HttpHeaders.AUTHORIZATION,auth);
        return headers;
    }
}
