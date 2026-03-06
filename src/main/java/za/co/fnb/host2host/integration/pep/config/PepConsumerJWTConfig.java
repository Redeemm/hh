package za.co.fnb.host2host.integration.pep.config;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.security.PrivateKey;
import java.util.Map;

@Component
@Slf4j
@Getter
public class PepConsumerJWTConfig {

    @Autowired
    private PepBaseJWTConfig pepBaseJWTConfig;

    @Autowired
    private PepPropertiesConfig pepPropertiesConfig;

    public long getTokenValidityInSeconds() {
        return pepPropertiesConfig.getTokenValidityInSeconds();
    }

    public Map<String, Object> getJwtHeader() {
        return pepBaseJWTConfig.getJwtHeader();
    }

    public String getIss() {
        return pepPropertiesConfig.getIss();
    }

    public String getKid(){
        return pepPropertiesConfig.getKid();
    }

    public PrivateKey getPrivateKey() {
        return pepBaseJWTConfig.getPrivateKey();
    }
}