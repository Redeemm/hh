package za.co.fnb.host2host.routes;

import lombok.RequiredArgsConstructor;
import org.apache.camel.model.rest.RestParamType;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import za.co.fnb.host2host.dto.userRole.AddUserRoleRequest;
import za.co.fnb.host2host.model.UserRole;
import za.co.fnb.host2host.processor.AuditProcessor;
import za.co.fnb.host2host.service.UserRoleService;

@Component
@RequiredArgsConstructor
public class UserRoleRoute extends RoutesTemplate {

    public static final String API_CONTROLLER = "user-roles";

    private final UserRoleService userRoleService;
    private final AuditProcessor auditProcessor;

    @Override
    public void configure() throws Exception {
        super.configure();

        rest(API_CONTROLLER)
                .description("User Role Management Endpoint")
                .tag("User Roles")
                .consumes(MediaType.APPLICATION_JSON_VALUE)
                .produces(MediaType.APPLICATION_JSON_VALUE)

                .get()
                    .id("getAllUserRoles")
                    .description("Retrieve all user roles")
                    .outType(UserRole[].class)
                    .to("direct:getAllUserRoles")

                .get("/{id}")
                    .id("getUserRoleById")
                    .description("Retrieve a user role by ID")
                    .param().name("id").type(RestParamType.path).dataType("integer").required(true).endParam()
                    .outType(UserRole.class)
                    .to("direct:getUserRoleById")

                .post()
                    .id("createUserRole")
                    .description("Create a new user role")
                    .type(AddUserRoleRequest.class)
                    .outType(UserRole.class)
                    .to("direct:createUserRole")

                .put("/{id}")
                    .id("updateUserRole")
                    .description("Update an existing user role")
                    .param().name("id").type(RestParamType.path).dataType("integer").required(true).endParam()
                    .type(UserRole.class)
                    .outType(UserRole.class)
                    .to("direct:updateUserRole")

                .delete("/{id}")
                    .id("deleteUserRole")
                    .description("Delete a user role by ID")
                    .param().name("id").type(RestParamType.path).dataType("integer").required(true).endParam()
                    .to("direct:deleteUserRole");

        from("direct:getAllUserRoles")
                .routeId("getAllUserRolesRoute")
                .bean(userRoleService, "findAll");

        from("direct:getUserRoleById")
                .routeId("getUserRoleByIdRoute")
                .process(exchange -> {
                    Integer id = Integer.parseInt(exchange.getIn().getHeader("id", String.class));
                    exchange.getIn().setBody(userRoleService.findById(id)
                            .orElseThrow(() -> new RuntimeException("UserRole not found with id: " + id)));
                });

        from("direct:createUserRole")
                .process(auditProcessor)
                .routeId("createUserRoleRoute")
                .to("bean-validator://addUserRoleValidator")
                .bean(userRoleService,"save")
                .process(exchange -> {
                    AddUserRoleRequest userRole = exchange.getIn().getBody(AddUserRoleRequest.class);
                    exchange.getIn().setBody(userRoleService.save(userRole));
                })
                .process(exchange -> auditProcessor.completeAudit(exchange,"Create new user role"))
        ;

        from("direct:updateUserRole")
                .routeId("updateUserRoleRoute")
                .process(exchange -> {
                    Integer id = Integer.parseInt(exchange.getIn().getHeader("id", String.class));
                    UserRole userRole = exchange.getIn().getBody(UserRole.class);
                    exchange.getIn().setBody(userRoleService.update(id, userRole));
                });

        from("direct:deleteUserRole")
                .routeId("deleteUserRoleRoute")
                .process(exchange -> {
                    Integer id = Integer.parseInt(exchange.getIn().getHeader("id", String.class));
                    userRoleService.deleteById(id);
                    exchange.getIn().setBody(null);
                });
    }
}
