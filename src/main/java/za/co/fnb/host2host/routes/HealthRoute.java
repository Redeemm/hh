package za.co.fnb.host2host.routes;

import lombok.RequiredArgsConstructor;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.model.rest.RestBindingMode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import za.co.fnb.host2host.processor.AuditProcessor;

@Component
@RequiredArgsConstructor
public class HealthRoute extends RoutesTemplate {

    @Value("${server.port}")
    private String serverPort;

    private final AuditProcessor auditProcessor;

    @Override
    public void configure() throws Exception{

        super.configure();

        rest("health")
                .tag("Health")
                .description("Host2Host API Health Check Endpoint")
                .id("health-check")
                .produces(MediaType.TEXT_PLAIN_VALUE)
                .bindingMode(RestBindingMode.auto)

                .get()
                    .id("healthCheck")
                    .outType(String.class)
                    .to("direct:healthCheck");

        from("direct:healthCheck")
                .process(exchange -> auditProcessor.startAudit(exchange, "Health Check", "Health"))
                .setBody(constant("Healthy!"))
                .process(auditProcessor::completeAudit);

    }

}
