package za.co.fnb.host2host.integration.pep.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
@Slf4j
public class PepJWTTokenHelper {

    @Autowired
    private PepConsumerJWTService pepConsumerJWTService;

    @Autowired
    private PepPropertiesConfig pepPropertiesConfig;

    public String getPepGetPaymentStatusBearerToken() {
        return pepConsumerJWTService.getBearerToken(pepPropertiesConfig.getPepConsumerGetPaymentStatusAud());
    }

    public String getPepGetAccountDetailsBearerToken() {
        return pepConsumerJWTService.getBearerToken(pepPropertiesConfig.getPepConsumerGetAccountDetailsAud());
    }
}
