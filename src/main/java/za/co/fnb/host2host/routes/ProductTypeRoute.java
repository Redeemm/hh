package za.co.fnb.host2host.routes;

import lombok.RequiredArgsConstructor;
import org.apache.camel.model.rest.RestParamType;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import za.co.fnb.host2host.dto.producttype.AddProductTypeRequest;
import za.co.fnb.host2host.dto.producttype.ProductTypeApiResponse;
import za.co.fnb.host2host.dto.producttype.ProductTypeSingleApiResponse;
import za.co.fnb.host2host.model.ProductType;
import za.co.fnb.host2host.processor.ApiResponseWrapperProcessor;
import za.co.fnb.host2host.processor.AuditProcessor;
import za.co.fnb.host2host.service.ProductTypeService;

@Component
@RequiredArgsConstructor
public class ProductTypeRoute extends RoutesTemplate {

    private final ProductTypeService productTypeService;
    private final AuditProcessor auditProcessor;
    private final ApiResponseWrapperProcessor apiResponseWrapperProcessor;

    private static final String page = "Product Type";

    @Override
    public void configure() throws Exception {
        super.configure();

        rest("product-types")
                .description("Product Type Management Endpoint")
                .tag("Product Types")
                .consumes(MediaType.APPLICATION_JSON_VALUE)
                .produces(MediaType.APPLICATION_JSON_VALUE)

                .get("/index")
                    .id("getAllProductTypes")
                    .description("Retrieve all product types")
                    .outType(ProductTypeApiResponse.class)
                    .to("direct:getAllProductTypes")

                .get("/view/{id}")
                    .id("getProductTypeById")
                    .description("Retrieve a product type by ID")
                    .param().name("id").type(RestParamType.path).dataType("integer").required(true).endParam()
                    .outType(ProductTypeSingleApiResponse.class)
                    .to("direct:getProductTypeById")

                .post("/add")
                    .id("createProductType")
                    .description("Create a new product type")
                    .type(AddProductTypeRequest.class)
                    .outType(ProductTypeSingleApiResponse.class)
                    .to("direct:createProductType")

                .put("/update/{id}")
                    .id("updateProductType")
                    .description("Update an existing product type")
                    .param().name("id").type(RestParamType.path).dataType("integer").required(true).endParam()
                    .type(ProductType.class)
                    .outType(ProductTypeSingleApiResponse.class)
                    .to("direct:updateProductType");


        from("direct:getAllProductTypes")
                .routeId("getAllProductTypesRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Get All Product Types", page))
                .bean(productTypeService, "findAll")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:getProductTypeById")
                .routeId("getProductTypeByIdRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Get Product Type By ID", page))
                .bean(productTypeService, "findById(${header.id})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:createProductType")
                .routeId("createProductTypeRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Create Product Type", page))
                .to("bean-validator://addProductTypeValidator")
                .bean(productTypeService, "save")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:updateProductType")
                .routeId("updateProductTypeRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Update Product Type", page))
                .bean(productTypeService, "update(${header.id}, ${body})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);
    }
}
