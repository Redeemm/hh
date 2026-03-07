package za.co.fnb.host2host.integration.pep.config;

import io.jsonwebtoken.Jwts;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.UUID;


@Service
@Slf4j
public class PepConsumerJWTService {

    @Autowired
    private PepConsumerJWTConfig pepConsumerJWTConfig;

    public String getBearerToken(String aud) {
        return "Bearer "+ generateJwtToken(aud);
    }

    private String generateJwtToken(String aud)  {
        long currentTimeMillis = System.currentTimeMillis();
        long expirationTimeMillis = (currentTimeMillis + (pepConsumerJWTConfig.getTokenValidityInSeconds() * 1000));
        return Jwts.builder()
                .header().add(pepConsumerJWTConfig.getJwtHeader()).and()
                .issuer(pepConsumerJWTConfig.getIss())
                .claim("aud",aud)
                .claim("kid",pepConsumerJWTConfig.getKid())
                .issuedAt(new Date(currentTimeMillis))
                .id(UUID.randomUUID().toString())
                .expiration(new Date(expirationTimeMillis))
                .signWith(pepConsumerJWTConfig.getPrivateKey(), Jwts.SIG.RS256).compact();
    }

}