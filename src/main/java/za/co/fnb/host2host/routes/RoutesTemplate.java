package za.co.fnb.host2host.routes;

import org.apache.camel.LoggingLevel;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.component.bean.validator.BeanValidationException;
import org.apache.camel.model.rest.RestBindingMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import za.co.fnb.host2host.processor.AuditProcessor;
import za.co.fnb.host2host.processor.BeanValidationErrorProcessor;
import za.co.fnb.host2host.processor.InternalExceptionProcessor;

@Component
public class RoutesTemplate extends RouteBuilder {

    @Value("${server.port}")
    private String serverPort;

    private static final String exceptionsPage = "Exceptions";

    @Autowired
    private AuditProcessor auditProcessor;
    @Autowired
    private InternalExceptionProcessor internalExceptionProcessor;
    @Autowired
    private BeanValidationErrorProcessor beanValidationErrorProcessor;

    @Override
    public void configure() throws Exception {

        restConfiguration()
                .component("platform-http")
                .contextPath("/host2host/api/v1")
                .apiContextPath("/api-docs")
                .apiProperty("api.title", "Host2Host API")
                .apiProperty("api.version", "1.0.0")
                .apiProperty("api.description", "API documentation for Host2Host application")
                .apiProperty("api.base.path", "/host2host/api/v1")
                .bindingMode(RestBindingMode.json)
                .skipBindingOnErrorCode(true)
                .enableCORS(true)
                .port(serverPort);

        onException(BeanValidationException.class)
                .log(LoggingLevel.INFO, "BeanValidationException handler was initiated")
                .handled(true)
                .process(beanValidationErrorProcessor)
                .process(auditProcessor::completeAudit)
                .marshal().json();

        onException(Exception.class)
                .log(LoggingLevel.INFO, "Exception handler was initiated.")
                .handled(true)
                .process(internalExceptionProcessor)
                .process(auditProcessor::completeAudit)
                .marshal().json();
    }
}
