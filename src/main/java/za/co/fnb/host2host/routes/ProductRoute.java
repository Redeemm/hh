package za.co.fnb.host2host.routes;

import lombok.RequiredArgsConstructor;
import org.apache.camel.model.rest.RestParamType;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import za.co.fnb.host2host.dto.product.AddProductRequest;
import za.co.fnb.host2host.dto.product.ProductApiResponse;
import za.co.fnb.host2host.dto.product.ProductSingleApiResponse;
import za.co.fnb.host2host.dto.product.UpdateProductRequest;
import za.co.fnb.host2host.processor.ApiResponseWrapperProcessor;
import za.co.fnb.host2host.processor.AuditProcessor;
import za.co.fnb.host2host.service.ProductService;

@Component
@RequiredArgsConstructor
public class ProductRoute extends RoutesTemplate {

    private final ProductService productService;
    private final AuditProcessor auditProcessor;
    private final ApiResponseWrapperProcessor apiResponseWrapperProcessor;

    private static final String page = "Product";

    @Override
    public void configure() throws Exception {
        super.configure();

        rest("products")
                .description("Product Management Endpoint")
                .tag("Products")
                .consumes(MediaType.APPLICATION_JSON_VALUE)
                .produces(MediaType.APPLICATION_JSON_VALUE)

                .get("/index")
                    .id("getAllProducts")
                    .description("Retrieve all products")
                    .outType(ProductApiResponse.class)
                    .to("direct:getAllProducts")

                .get("/view/{id}")
                    .id("getProductById")
                    .description("Retrieve a product by ID")
                    .param().name("id").type(RestParamType.path).dataType("integer").required(true).endParam()
                    .outType(ProductSingleApiResponse.class)
                    .to("direct:getProductById")

                .post("/add")
                    .id("createProduct")
                    .description("Create a new product")
                    .type(AddProductRequest.class)
                    .outType(ProductSingleApiResponse.class)
                    .to("direct:createProduct")

                .put("/update/{id}")
                    .id("updateProduct")
                    .description("Update an existing product")
                    .param().name("id").type(RestParamType.path).dataType("integer").required(true).endParam()
                    .type(UpdateProductRequest.class)
                    .outType(ProductSingleApiResponse.class)
                    .to("direct:updateProduct");


        from("direct:getAllProducts")
                .routeId("getAllProductsRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Get All Products", page))
                .bean(productService, "findAll")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:getProductById")
                .routeId("getProductByIdRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Get Product By ID", page))
                .bean(productService, "getById(${header.id})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:createProduct")
                .routeId("createProductRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Create Product", page))
                .to("bean-validator://addProductValidator")
                .bean(productService, "save")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);

        from("direct:updateProduct")
                .routeId("updateProductRoute")
                .process(exchange -> auditProcessor.startAudit(exchange, "Update Product", page))
                .bean(productService, "update(${header.id}, ${body})")
                .process(apiResponseWrapperProcessor)
                .process(auditProcessor::completeAudit);
    }
}
