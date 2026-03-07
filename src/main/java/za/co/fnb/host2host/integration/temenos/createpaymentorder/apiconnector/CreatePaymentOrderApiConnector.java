package za.co.fnb.host2host.integration.temenos.createpaymentorder.apiconnector;

import io.netty.handler.ssl.SslContext;
import io.netty.handler.ssl.SslContextBuilder;
import io.netty.handler.ssl.util.InsecureTrustManagerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.stereotype.Component;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import reactor.netty.http.client.HttpClient;
import za.co.fnb.host2host.integration.temenos.createpaymentorder.exception.TemenosCreatePaymentOrderException;
import za.co.fnb.host2host.integration.temenos.createpaymentorder.generated.v1.BusinessScreenErrorResponse;
import za.co.fnb.host2host.integration.temenos.createpaymentorder.generated.v1.CreatePaymentOrder;
import za.co.fnb.host2host.integration.temenos.createpaymentorder.generated.v1.PaymentOrderResponse;
import za.co.fnb.host2host.integration.temenos.createpaymentorder.generated.v1.ScreenErrorResponse;
import za.co.fnb.host2host.integration.temenos.createpaymentorder.generated.v1.SystemScreenErrorResponse;

import javax.net.ssl.SSLException;
import java.util.List;

@Component
public class CreatePaymentOrderApiConnector {

    private final WebClient webClient;

    public CreatePaymentOrderApiConnector(
            @Value("${temenos.adaptor.create.payment.order.uri}") String url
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

    public PaymentOrderResponse createPaymentOrder(CreatePaymentOrder request) {

        return webClient.post()
                .headers(h -> h.addAll(getHeaders()))
                .bodyValue(request)
                .retrieve()
                .bodyToMono(PaymentOrderResponse.class)
                .block();
    }

    private HttpHeaders getHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        return headers;
    }
}
