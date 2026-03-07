package za.co.fnb.host2host.integration.temenos.createpaymentorder.exception;

import lombok.Getter;

@Getter
public class TemenosCreatePaymentOrderException extends RuntimeException {

    private final int statusCode;
    private final Object errorResponse;

    public TemenosCreatePaymentOrderException(int statusCode, Object errorResponse) {
        super("Temenos API error [" + statusCode + "]: " + errorResponse);
        this.statusCode = statusCode;
        this.errorResponse = errorResponse;
    }
}
