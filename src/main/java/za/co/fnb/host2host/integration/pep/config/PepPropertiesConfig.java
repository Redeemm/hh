package za.co.fnb.host2host.integration.pep.config;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Getter
@Configuration
public class PepPropertiesConfig {

    @Value("${pep.consumer.iris.jwt.private.cert.path}")
    private String pepConsumerStockMsPrivateKeyCertPath;

    @Value("${pep.consumer.iris.jwt.claims.token-validity}")
    private long tokenValidityInSeconds;

    @Value("${pep.consumer.iris.jwt.claims.iss}")
    private String iss;

    @Value("${pep.consumer.iris.jwt.header.kid}")
    private String kid;

    @Value("${pep.consumer.iris.jwt.header.typ}")
    private String typ;

    @Value("${pep.consumer.iris.jwt.header.alg}")
    private String alg;

    @Value("${pep.consumer.iris.get.payment.status.uri}")
    private String pepConsumerGetPaymentStatusUri;

    @Value("${pep.consumer.iris.get.account.details.uri}")
    private String pepConsumerGetAccountDetailsUri;

    @Value("${pep.consumer.iris.create.payment.order.uri}")
    private String pepConsumerCreatePaymentOrderUri;

    @Value("${pep.consumer.iris.create.payment.order.aud}")
    private String pepConsumerCreatePaymentOrderAud;

    @Value("${pep.consumer.iris.get.payment.status.aud}")
    private String pepConsumerGetPaymentStatusAud;

}
