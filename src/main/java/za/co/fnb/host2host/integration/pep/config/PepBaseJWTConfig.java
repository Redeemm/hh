package za.co.fnb.host2host.integration.pep.config;

import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

@Component
@Slf4j
@Getter
public class PepBaseJWTConfig {

    private PrivateKey privateKey;

    private Map<String, Object> jwtHeader;

    @Autowired
    private PepPropertiesConfig pepPropertiesConfig;

    @Autowired
    private ResourceLoader resourceLoader;

    @PostConstruct
    public void init() {
        generatePrivateKey();
        generateJwtHeader();
    }

    private void generateJwtHeader() {
        jwtHeader = new HashMap<>();
        jwtHeader.put("alg", pepPropertiesConfig.getAlg());
//        jwtHeader.put("typ", pepPropertiesConfig.getTyp());
//        jwtHeader.put("kid", pepPropertiesConfig.getKid());
    }

    private void generatePrivateKey() {
        final Resource resource = resourceLoader.getResource(pepPropertiesConfig.getPepConsumerStockMsPrivateKeyCertPath());
        try (InputStream inputStream = resource.getInputStream()) {
            String privateKeyStr = IOUtils.toString(inputStream, Charset.defaultCharset());
            BufferedReader r = new BufferedReader(new StringReader(privateKeyStr));
            String line;
            StringBuilder sb = new StringBuilder();
            while ((line = r.readLine()) != null) {
                if (line.contains("PRIVATE KEY")) {
                    continue;
                }
                sb.append(line);
            }

            byte[] pkcs8EncodedBytes = Base64.getDecoder().decode(sb.toString());

            PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(pkcs8EncodedBytes);
            KeyFactory kf = KeyFactory.getInstance("RSA");
            privateKey = kf.generatePrivate(keySpec);

        } catch (Exception e) {
            String msg = "Failed to read private key to generate JWT token";
            log.error(msg, e);
            throw new IllegalArgumentException(msg, e);
        }
    }
}