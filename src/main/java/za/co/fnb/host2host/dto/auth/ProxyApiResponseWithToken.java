package za.co.fnb.host2host.dto.auth;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import za.co.fnb.camp.security.proxy.dto.response.ProxyApiResponse;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProxyApiResponseWithToken {

    private ProxyApiResponse proxyApiResponse;
    private String token;
    private String userRole;
}
