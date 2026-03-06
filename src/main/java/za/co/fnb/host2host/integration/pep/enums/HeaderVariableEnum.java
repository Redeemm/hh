package za.co.fnb.host2host.integration.pep.enums;

import lombok.Getter;

public enum HeaderVariableEnum {

    REQUEST_ID("X-Request-ID"),
    CORRELATION_ID("X-Correlation-ID"),
    X_IDEMPOTENCY_KEY("X-Idempotency-Key"),
    X_B3_TRACEID("X-B3-TraceId"),
    CONSUMER_ID("X-Consumer-ID"),
    CONSUMER_USERNAME("X-Consumer-Username"),
    SERVICE_PATH("x-forwarded-path"),


    ORG_ID("X-OrgId"),

    GATEWAY_API_ID("x-apigw-api-id");

    HeaderVariableEnum(String name){
        this.name = name;
    }

    @Getter
    private String name;

}
