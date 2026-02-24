package za.co.fnb.host2host.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import za.co.fnb.camp.core.dto.apiresponse.PaginatedApiResponse;
import za.co.fnb.host2host.dto.product.AddProductRequest;
import za.co.fnb.host2host.dto.product.ProductListParams;
import za.co.fnb.host2host.dto.product.ProductResponse;
import za.co.fnb.host2host.dto.product.UpdateProductRequest;
import za.co.fnb.host2host.model.Product;
import za.co.fnb.host2host.model.ProductType;
import za.co.fnb.host2host.repository.ProductRepository;
import za.co.fnb.host2host.repository.ProductServiceRepository;
import za.co.fnb.host2host.repository.ProductTypeRepository;
import za.co.fnb.host2host.spec.ProductSpecification;

import static za.co.fnb.camp.core.utils.ApiResponseUtil.wrapInPaginatedResponse;
import static za.co.fnb.camp.core.utils.Utils.calculatePageNumber;
import static za.co.fnb.camp.core.utils.Utils.calculatePageSize;

@Service
@Transactional
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductTypeRepository productTypeRepository;
    private final ProductServiceRepository productServiceRepository;
    private final ModelMapper modelMapper;

    public PaginatedApiResponse<ProductResponse> list(ProductListParams params) {

        Specification<Product> spec = ProductSpecification.searchByKeyword(params.getSearch())
                .and(ProductSpecification.hasName(params.getName()))
                .and(ProductSpecification.hasCode(params.getCode()))
                .and(ProductSpecification.hasStatus(params.getStatus()))
                .and(ProductSpecification.hasTypeId(params.getTypeId()));

        int pageNum = calculatePageNumber(params.getPage());
        int pageSize = calculatePageSize(params.getLimit());

        var result = productRepository.findAll(
                spec,
                PageRequest.of(pageNum, pageSize, Sort.by("productId").descending())
        );

        var productResponses = result.getContent().stream()
                .map(product -> modelMapper.map(product, ProductResponse.class))
                .toList();

        return wrapInPaginatedResponse(
                "SUCCESS",
                (int) result.getTotalElements(),
                productResponses,
                (int) result.getTotalElements(),
                pageSize,
                result.getTotalPages(),
                pageNum
        );
    }

    public ProductResponse save(AddProductRequest request) {

        ProductType productType = productTypeRepository.findById(request.getProductTypeId())
                .orElseThrow(() -> new RuntimeException("ProductType not found with id: " + request.getProductTypeId()));

        Product product = Product.builder()
                .name(request.getName())
                .code(request.getCode().toUpperCase())
                .type(productType)
                .build();

        var createdProduct = productRepository.save(product);

        return modelMapper.map(createdProduct, ProductResponse.class);
    }

    public ProductResponse update(Integer id, UpdateProductRequest request) {

        Product product = this.get(id);
        if(request.getName() != null) product.setName(request.getName());
        if(request.getCode() != null) product.setCode(request.getCode());
        if(request.getStatus() != null) product.setStatus(request.getStatus());
        if(request.getTypeId() != null) {
            ProductType productType = productTypeRepository.findById(request.getTypeId())
                    .orElseThrow(() -> new RuntimeException("ProductType not found with id: " + request.getTypeId()));
            product.setType(productType);
        }

        return modelMapper.map(product,ProductResponse.class);
    }

    public void deleteById(Integer id) {
        productRepository.deleteById(id);
    }

    public ProductResponse getById(Integer id) {
        Product product = this.get(id);
        return modelMapper.map(product, ProductResponse.class);
    }

    private Product get(Integer id) {
        return productRepository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("Product not found with id: " + id));
    }
}
