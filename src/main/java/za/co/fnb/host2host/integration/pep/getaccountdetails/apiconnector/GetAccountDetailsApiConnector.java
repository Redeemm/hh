package za.co.fnb.host2host.integration.pep.getaccountdetails.apiconnector;

import io.netty.handler.ssl.SslContext;
import io.netty.handler.ssl.SslContextBuilder;
import io.netty.handler.ssl.util.InsecureTrustManagerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;
import za.co.fnb.host2host.integration.pep.config.PepJWTTokenHelper;
import za.co.fnb.host2host.integration.pep.enums.HeaderVariableEnum;
import za.co.fnb.host2host.integration.pep.getaccountdetails.generated.v1.AccountDetailsDataRequestBody;
import za.co.fnb.host2host.integration.pep.getaccountdetails.generated.v1.AccountDetailsResponse;

import javax.net.ssl.SSLException;
import java.util.List;
import java.util.UUID;

@Component
public class GetAccountDetailsApiConnector {

    private final WebClient webClient;

    @Autowired
    private PepJWTTokenHelper pepJWTTokenHelper;

    public GetAccountDetailsApiConnector(
            @Value("${pep.consumer.iris.get.account.details.uri}") String url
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

    public AccountDetailsResponse getAccountDetails(AccountDetailsDataRequestBody request) {

        return webClient.post()
                .headers(h -> h.addAll(getHeaders()))
                .bodyValue(request)
                .retrieve()
                .bodyToMono(AccountDetailsResponse.class)
                .block();
    }

    private HttpHeaders getHeaders() {

        String auth = pepJWTTokenHelper.getPepGetAccountDetailsBearerToken();

        HttpHeaders headers = new HttpHeaders();
        headers.set(HeaderVariableEnum.REQUEST_ID.getName(), UUID.randomUUID().toString());
        headers.set(HeaderVariableEnum.CORRELATION_ID.getName(), UUID.randomUUID().toString());
        headers.set(HeaderVariableEnum.X_IDEMPOTENCY_KEY.getName(), UUID.randomUUID().toString());
        headers.set(HeaderVariableEnum.X_B3_TRACEID.getName(), UUID.randomUUID().toString());
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.set(HttpHeaders.AUTHORIZATION, auth);
        return headers;
    }
}
