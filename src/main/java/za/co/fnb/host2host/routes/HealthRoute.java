package za.co.fnb.host2host.routes;

import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.model.rest.RestBindingMode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

@Component
public class HealthRoute extends RoutesTemplate {

    @Value("${server.port}")
    private String serverPort;

    @Override
    public void configure() throws Exception{

        super.configure();
//        restConfiguration()
//                .component("platform-http")
//                .contextPath("/host2host/api/v1")
//                .bindingMode(RestBindingMode.json)
//                .enableCORS(true)
//                .port(serverPort);

        rest("health").description("Host2Host API Health Check Endpoint")
                .id("health-check-v1")
                .produces(MediaType.TEXT_PLAIN_VALUE)
                .bindingMode(RestBindingMode.auto)
                .get()
                    .outType(String.class)
                    .to("direct:healthCheck");

        from("direct:healthCheck")
                .setBody(constant("Healthy"));

    }

}
