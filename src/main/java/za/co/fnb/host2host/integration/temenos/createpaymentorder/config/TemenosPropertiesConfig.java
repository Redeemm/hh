package za.co.fnb.host2host.integration.temenos.createpaymentorder.config;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Getter
@Configuration
public class TemenosPropertiesConfig {

    @Value("${temenos.adaptor.create.payment.order.uri}")
    private String temenosCreatePaymentOrderUri;
}
