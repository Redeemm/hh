package za.co.fnb.host2host.routes;

import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.model.rest.RestBindingMode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class RoutesTemplate extends RouteBuilder {

    @Value("${server.port}")
    private String serverPort;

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
                .enableCORS(true)
                .port(serverPort);
    }
}
