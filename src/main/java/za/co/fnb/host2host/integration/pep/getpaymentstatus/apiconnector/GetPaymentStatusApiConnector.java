package za.co.fnb.host2host.integration.pep.getpaymentstatus.apiconnector;

import io.netty.handler.ssl.SslContext;
import io.netty.handler.ssl.SslContextBuilder;
import io.netty.handler.ssl.util.InsecureTrustManagerFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientRequestException;
import reactor.netty.http.client.HttpClient;
import reactor.util.retry.Retry;
import za.co.fnb.host2host.integration.pep.config.PepJWTTokenHelper;
import za.co.fnb.host2host.integration.pep.enums.HeaderVariableEnum;
import za.co.fnb.host2host.integration.pep.getpaymentstatus.generated.v1.GetPaymentStatusDataRequestBody;
import za.co.fnb.host2host.integration.pep.getpaymentstatus.generated.v1.PaymentStatusResponse;

import javax.net.ssl.SSLException;
import java.time.Duration;
import java.util.UUID;

@Slf4j
@Component
public class GetPaymentStatusApiConnector {

    private final WebClient webClient;

    @Autowired
    private PepJWTTokenHelper pepJWTTokenHelper;

    public GetPaymentStatusApiConnector(
            @Value("${pep.consumer.iris.get.payment.status.uri}") String url
    ) throws SSLException {

        SslContext sslContext = SslContextBuilder.forClient()
                .trustManager(InsecureTrustManagerFactory.INSTANCE)
                .build();

        HttpClient httpClient = HttpClient.create()
                .secure(sslContextSpec -> sslContextSpec.sslContext(sslContext));

        this.webClient = WebClient.builder()
                .clientConnector(new ReactorClientHttpConnector(httpClient))
                .baseUrl(url)
                .build();
    }

    public PaymentStatusResponse getPaymentStatus(GetPaymentStatusDataRequestBody request) {

        var response = webClient.post()
                .headers(h -> h.addAll(getHeaders()))
                .bodyValue(request)
                .retrieve()
                .bodyToMono(PaymentStatusResponse.class)
                .retryWhen(Retry.fixedDelay(3, Duration.ofSeconds(2))
                        .filter(throwable -> throwable instanceof WebClientRequestException)
                        .onRetryExhaustedThrow((spec,signal)-> signal.failure())
                )
                .block();

        log.info("Received response from PEP Get Payment Status API: {}", response);

        return response;
    }

    private HttpHeaders getHeaders() {

        String auth = pepJWTTokenHelper.getPepGetPaymentStatusBearerToken();

        log.info("Generated JWT Bearer token for PEP Get Payment Status API: {}", auth);

        HttpHeaders headers = new HttpHeaders();
        headers.set(HeaderVariableEnum.REQUEST_ID.getName(), UUID.randomUUID().toString());
        headers.set(HeaderVariableEnum.CORRELATION_ID.getName(), UUID.randomUUID().toString());
        headers.set(HeaderVariableEnum.X_IDEMPOTENCY_KEY.getName(), UUID.randomUUID().toString());
        headers.set(HeaderVariableEnum.X_B3_TRACEID.getName(), UUID.randomUUID().toString());
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(java.util.List.of(MediaType.APPLICATION_JSON));
        headers.set(HttpHeaders.AUTHORIZATION, auth);
        return headers;
    }
}
