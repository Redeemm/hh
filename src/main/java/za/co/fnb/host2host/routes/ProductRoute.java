package za.co.fnb.host2host.routes;

import lombok.RequiredArgsConstructor;
import org.apache.camel.model.rest.RestParamType;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import za.co.fnb.host2host.dto.product.AddProductRequest;
import za.co.fnb.host2host.dto.product.ProductListParams;
import za.co.fnb.host2host.dto.product.ProductPaginatedApiResponse;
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
                    .description("Retrieve all products with optional filtering")
                    .param().name("page").type(RestParamType.query).dataType("integer").description("Page number (0-indexed)").required(false).endParam()
                    .param().name("limit").type(RestParamType.query).dataType("integer").description("Number of items per page").required(false).endParam()
                    .param().name("search").type(RestParamType.query).dataType("string").description("Search by name or code").required(false).endParam()
                    .param().name("name").type(RestParamType.query).dataType("string").description("Filter by name (partial match)").required(false).endParam()
                    .param().name("code").type(RestParamType.query).dataType("string").description("Filter by code (partial match)").required(false).endParam()
                    .param().name("status").type(RestParamType.query).dataType("string").description("Filter by status (ENABLED/DISABLED)").required(false).endParam()
                    .param().name("typeId").type(RestParamType.query).dataType("integer").description("Filter by product type ID").required(false).endParam()
                    .outType(ProductPaginatedApiResponse.class)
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
                .process(exchange -> {
                    auditProcessor.startAudit(exchange, "Get All Products", page);

                    var params = new ProductListParams();
                    params.setPage(exchange.getIn().getHeader("page", Integer.class));
                    params.setLimit(exchange.getIn().getHeader("limit", Integer.class));
                    params.setSearch(exchange.getIn().getHeader("search", String.class));
                    params.setName(exchange.getIn().getHeader("name", String.class));
                    params.setCode(exchange.getIn().getHeader("code", String.class));
                    params.setStatus(exchange.getIn().getHeader("status", za.co.fnb.host2host.enums.ProductStatus.class));
                    params.setTypeId(exchange.getIn().getHeader("typeId", Integer.class));
                    exchange.getIn().setBody(params);
                })
                .bean(productService, "list(${body})")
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
