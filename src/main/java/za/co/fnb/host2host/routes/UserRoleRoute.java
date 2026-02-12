package za.co.fnb.host2host.routes;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import za.co.fnb.host2host.model.UserRole;

@Component
public class UserRoleRoute extends RoutesTemplate {

    public static final String API_CONTROLLER = "user-roles";

    @Override
    public void configure() throws Exception {
        super.configure();

        rest(API_CONTROLLER)
                .description("User Role Management Endpoint")
                .tag("User Roles")
                .consumes(MediaType.APPLICATION_JSON_VALUE)
                .produces(MediaType.APPLICATION_JSON_VALUE)

                .get("view")
                    .id("getAllUserRoles")
                    .description("Endpoint to retrieve all user roles")
                    .outType(UserRole.class)
                    .to("direct:getUserRolesRoute");
    }
}
