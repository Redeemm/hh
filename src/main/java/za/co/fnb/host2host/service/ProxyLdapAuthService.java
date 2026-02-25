package za.co.fnb.host2host.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import za.co.fnb.camp.security.dto.auth.AuthenticationRequest;
import za.co.fnb.camp.security.proxy.dto.request.ProxySearchAuthenticate2FARequest;
import za.co.fnb.camp.security.proxy.dto.response.ProxyApiResponse;
import za.co.fnb.camp.security.proxy.v2.AdProxyV2Service;
import za.co.fnb.camp.security.proxy.v3.AdProxyV3Service;
import za.co.fnb.camp.security.utils.JwtUtil;
import za.co.fnb.host2host.dto.auth.ProxyApiResponseWithToken;


import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import static za.co.fnb.camp.core.utils.ApiResponseUtil.SUCCESS_CODE;

@Service
@RequiredArgsConstructor
public class ProxyLdapAuthService {

    private final JwtUtil jwtUtil;
    private final AdProxyV3Service adProxyV3Service;
    private final AdProxyV2Service adProxyV2Service;
    private final UserRoleService userRoleService;

    @Value("${app.src:HOST-2-HOST}")
    private String srcApp;

    public ProxyApiResponse proxyV3SearchAuthenticate2FA(AuthenticationRequest request){


        var proxyRequest = ProxySearchAuthenticate2FARequest.builder()
                .appName(srcApp)
                .userId(request.getFnumber())
                .password(request.getPassword())
                .build();

        return adProxyV3Service.searchAuthenticate2FA(proxyRequest);
    }

    public ProxyApiResponseWithToken proxyV3ValidateOtp(String id, String otp){
        var response = adProxyV3Service.validateOtp(id,otp);

        if(response.getStatusCode().equals(SUCCESS_CODE)){
            return generateUserToken(response);
        }

        return ProxyApiResponseWithToken.builder()
                .proxyApiResponse(response)
                .build();
    }

    public ProxyApiResponseWithToken proxyV2Status(String id){
        var response = adProxyV2Service.getStatus(id);

        if(response.getStatusCode().equals(SUCCESS_CODE)){
            return generateUserToken(response);
        }

        return ProxyApiResponseWithToken.builder()
                .proxyApiResponse(response)
                .build();
    }

    private ProxyApiResponseWithToken generateUserToken( ProxyApiResponse proxyApiResponse){

        String fNumber = proxyApiResponse.getMetaData().getUserId();

        Date expiryDate = new Date(System.currentTimeMillis() + TimeUnit.MINUTES.toMillis(60) );
        Map<String, Object> claims = new HashMap<>();
        claims.put("src", "host-2-host-api");

        String token = jwtUtil.generateToken(claims,fNumber, expiryDate);

        return ProxyApiResponseWithToken.builder()
                .proxyApiResponse(proxyApiResponse)
                .userRole("user")
                .token(token)
                .build();
    }
}
