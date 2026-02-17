package za.co.fnb.host2host.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.service.spi.ServiceException;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import za.co.fnb.camp.core.dto.apiresponse.PaginatedApiResponse;
import za.co.fnb.host2host.dto.productservice.AddProductServiceRequest;
import za.co.fnb.host2host.dto.productservice.ProductServiceResponse;
import za.co.fnb.host2host.dto.productservice.UpdateProductServiceRequest;
import za.co.fnb.host2host.model.Product;
import za.co.fnb.host2host.model.ProductService;
import za.co.fnb.host2host.repository.ProductRepository;
import za.co.fnb.host2host.repository.ProductServiceRepository;

import java.time.LocalDateTime;
import java.util.List;

import static za.co.fnb.camp.core.utils.ApiResponseUtil.wrapInPaginatedResponse;
import static za.co.fnb.camp.core.utils.Utils.calculatePageNumber;
import static za.co.fnb.camp.core.utils.Utils.calculatePageSize;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class ProductServiceService {

    private final ProductServiceRepository productServiceRepository;
    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;

    public List<ProductService> findAll() {
        return productServiceRepository.findAll();
    }

    public PaginatedApiResponse<ProductServiceResponse> findAllByProductId(Integer productId, Integer page, Integer limit) {

        int pageNum = calculatePageNumber(page);
        int pageSize = calculatePageSize(limit);

        var pageable = PageRequest.of(pageNum, pageSize, Sort.by("productServiceId").descending());

        var result = productServiceRepository.findAllByProduct_ProductId(productId, pageable);
        var data = result.map(ps -> modelMapper.map(ps, ProductServiceResponse.class)).getContent();

        return PaginatedApiResponse.<ProductServiceResponse>builder()
                .statusMessage("SUCCESS")
                .serverTimestamp(LocalDateTime.now())
                .statusCode("000")
                .records(data)
                .recordCount(result.getNumberOfElements())
                .totalRecords((int) result.getTotalElements())
                .pageNumber(pageNum)
                .totalPages(result.getTotalPages())
                .build();

//        return wrapInPaginatedResponse(
//                "SUCCESS",
//                data,
//                (int) result.getTotalElements(),
//                pageSize,
//                result.getTotalPages(),
//                pageNum
//        );
    }

    public ProductServiceResponse save(AddProductServiceRequest request) {

        // Check for existing service with the same code
        ProductService existingService = productServiceRepository.findByCode(request.getCode().toUpperCase()).orElse(null);
        if (existingService != null) {
            log.info("Failed to create : ProductService with code {} already exists", request.getCode());
            throw new ServiceException("ProductService with code " + request.getCode() + " already exists.");
        }

        // Fetch the associated product
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + request.getProductId()));

        ProductService productService = ProductService.builder()
                .name(request.getName())
                .code(request.getCode().toUpperCase())
                .product(product)
                .build();

        var createdProductService = productServiceRepository.save(productService);

        return modelMapper.map(createdProductService, ProductServiceResponse.class);
    }

    public ProductServiceResponse update(Integer id, UpdateProductServiceRequest request) {
        ProductService productService = this.get(id);

        if (request.getName() != null) productService.setName(request.getName());
        if (request.getCode() != null) productService.setCode(request.getCode());
        if (request.getStatus() != null) productService.setStatus(request.getStatus());
        if (request.getProductId() != null) {
            Product product = productRepository.findById(request.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found with id: " + request.getProductId()));
            productService.setProduct(product);
        }

        return modelMapper.map(productService, ProductServiceResponse.class);
    }

    public void deleteById(Integer id) {
        productServiceRepository.deleteById(id);
    }

    public ProductServiceResponse getById(Integer id) {
        ProductService productService = this.get(id);
        return modelMapper.map(productService, ProductServiceResponse.class);
    }

    private ProductService get(Integer id) {
        return productServiceRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("ProductService not found with id: " + id));
    }

    public ProductServiceResponse getByCode(String code) {
        var productService = productServiceRepository.findByCode(code.toUpperCase())
                .orElseThrow(() -> new EntityNotFoundException("ProductService not found with code: " + code));
        return modelMapper.map(productService, ProductServiceResponse.class);
    }
}
