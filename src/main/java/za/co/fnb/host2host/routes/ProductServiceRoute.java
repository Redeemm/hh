package za.co.fnb.host2host.routes;

import lombok.RequiredArgsConstructor;
import org.apache.camel.model.rest.RestParamType;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import za.co.fnb.host2host.dto.productservice.AddProductServiceRequest;
import za.co.fnb.host2host.dto.productservice.ProductServiceApiResponse;
import za.co.fnb.host2host.dto.productservice.ProductServiceSingleApiResponse;
import za.co.fnb.host2host.dto.productservice.UpdateProductServiceRequest;
import za.co.fnb.host2host.processor.ApiResponseWrapperProcessor;
import za.co.fnb.host2host.processor.AuditProcessor;
import za.co.fnb.host2host.service.ProductServiceService;

@Component
@RequiredArgsConstructor
public class ProductServiceRoute extends RoutesTemplate {

    private final ProductServiceService productServiceService;
    private final AuditProcessor auditProcessor;
    private final ApiResponseWrapperProcessor apiResponseWrapperProcessor;

    private static final String page = "Product Service";

    @Override
    public void configure() throws Exception {
        super.configure();

        rest("product-services")
                .description("Product Service Management Endpoint")
                .tag("Product Services")
                .consumes(MediaType.APPLICATION_JSON_VALUE)
                .produces(MediaType.APPLICATION_JSON_VALUE)

                .get("/index")
                    .id("getAllProductServices")
                    .description("Retrieve all product services")
                    .outType(ProductServiceApiResponse.class)
                    .to("direct:getAllProductServices")

                .get("/index/{productId}")
                    .id("getProductServicesByProductId")
                    .description("Retrieve all product services belonging to a product")
                    .param().name("productId").type(RestParamType.path).dataType("integer").required(true).endParam()
                    .param().name("page").type(RestParamType.query).dataType("integer").required(false).description("Page number (0-indexed)").endParam()
                    .param().name("limit").type(RestParamType.query).dataType("integer").required(false).description("Number of items per page").endParam()
                    .outType(ProductServiceApiResponse.class)
                    .to("direct:getProductServicesByProductId")

                .get("/view/{id}")
                    .id("getProductServiceById")
                    .description("Retrieve a product service by ID")
                    .param().name("id").type(RestParamType.path).dataType("integer").required(true).endParam()
                    .outType(ProductServiceSingleApiResponse.class)
                    .to("direct:getProductServiceById")

                .post("/add")
                    .id("createProductService")
                    .description("Create a new product service")
                    .type(AddProductServiceRequest.class)
                    .outType(ProductServiceSingleApiResponse.class)
                    .to("direct:createProductService")

                .put("/update/{id}")
                    .id("updateProductService")
                    .description("Update an existing product service")
                    .param().name("id").type(RestParamType.path).dataType("integer").required(true).endParam()
                    .type(UpdateProductServiceRequest.class)
                    .outType(ProductServiceSingleApiResponse.class)
                    .to("direct:updateProductService");


        from("direct:getAllProductServices")
                .routeId("getAllProductServicesRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Get All Product Services", page))
                .bean(productServiceService, "findAll")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:getProductServicesByProductId")
                .routeId("getProductServicesByProductIdRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Get Product Services By Product ID", page))
                .bean(productServiceService, "findAllByProductId(${header.productId}, ${header.page}, ${header.limit})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:getProductServiceById")
                .routeId("getProductServiceByIdRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Get Product Service By ID", page))
                .bean(productServiceService, "getById(${header.id})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:createProductService")
                .routeId("createProductServiceRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Create Product Service", page))
                .to("bean-validator://addProductServiceValidator")
                .bean(productServiceService, "save")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:updateProductService")
                .routeId("updateProductServiceRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Update Product Service", page))
                .bean(productServiceService, "update(${header.id}, ${body})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);
    }
}
