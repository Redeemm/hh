package za.co.fnb.host2host.routes;

import lombok.RequiredArgsConstructor;
import org.apache.camel.model.rest.RestParamType;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import za.co.fnb.camp.core.dto.apiresponse.ApiResponse;
import za.co.fnb.host2host.dto.audit.AuditResponse;
import za.co.fnb.host2host.dto.userRole.AddUserRoleRequest;
import za.co.fnb.host2host.dto.userRole.UserRoleApiResponse;
import za.co.fnb.host2host.dto.userRole.UserRoleSingleApiResponse;
import za.co.fnb.host2host.model.UserRole;
import za.co.fnb.host2host.processor.ApiResponseWrapperProcessor;
import za.co.fnb.host2host.processor.AuditProcessor;
import za.co.fnb.host2host.service.UserRoleService;

@Component
@RequiredArgsConstructor
public class UserRoleRoute extends RoutesTemplate {

    private final UserRoleService userRoleService;
    private final AuditProcessor auditProcessor;
    private final ApiResponseWrapperProcessor apiResponseWrapperProcessor;

    private static final String page = "User Role";

    @Override
    public void configure() throws Exception {
        super.configure();

        rest("user-roles")
                .description("User Role Management Endpoint")
                .tag("User Roles")
                .consumes(MediaType.APPLICATION_JSON_VALUE)
                .produces(MediaType.APPLICATION_JSON_VALUE)

                .get("/index")
                    .id("getAllUserRoles")
                    .description("Retrieve all user roles")
                    .outType(UserRoleApiResponse.class)
                    .to("direct:getAllUserRoles")

                .get("/view/{id}")
                    .id("getUserRoleById")
                    .description("Retrieve a user role by ID")
                    .param().name("id").type(RestParamType.path).dataType("integer").required(true).endParam()
                    .outType(UserRoleSingleApiResponse.class)
                    .to("direct:getUserRoleById")

                .post("/add")
                    .id("createUserRole")
                    .description("Create a new user role")
                    .type(AddUserRoleRequest.class)
                    .outType(UserRoleSingleApiResponse.class)
                    .to("direct:createUserRole")

                .put("/update/{id}")
                    .id("updateUserRole")
                    .description("Update an existing user role")
                    .param().name("id").type(RestParamType.path).dataType("integer").required(true).endParam()
                    .type(UserRole.class)
                    .outType(UserRoleSingleApiResponse.class)
                    .to("direct:updateUserRole");


        from("direct:getAllUserRoles")
                .routeId("getAllUserRolesRoute")
                .process(exchange -> auditProcessor.startAudit(exchange,"Get All User Roles", page))
                .bean(userRoleService, "findAll")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:createUserRole")
                .routeId("createUserRoleRoute")
                .process(exchange -> auditProcessor.startAudit(exchange,"Create User Role", page))
                .to("bean-validator://addUserRoleValidator")
                .bean(userRoleService,"save")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

    }
}
