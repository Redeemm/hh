package za.co.fnb.host2host.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import za.co.fnb.host2host.dto.productService.AddProductServiceRequest;
import za.co.fnb.host2host.dto.productService.ProductServiceResponse;
import za.co.fnb.host2host.dto.productService.UpdateProductServiceRequest;
import za.co.fnb.host2host.model.Product;
import za.co.fnb.host2host.model.ProductService;
import za.co.fnb.host2host.repository.ProductRepository;
import za.co.fnb.host2host.repository.ProductServiceRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceService {

    private final ProductServiceRepository productServiceRepository;
    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;

    public List<ProductService> findAll() {
        return productServiceRepository.findAll();
    }

    @Transactional
    public ProductServiceResponse save(AddProductServiceRequest request) {
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + request.getProductId()));

        ProductService productService = ProductService.builder()
                .name(request.getName())
                .code(request.getCode())
                .product(product)
                .build();

        var createdProductService = productServiceRepository.save(productService);

        return modelMapper.map(createdProductService, ProductServiceResponse.class);
    }

    @Transactional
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

    @Transactional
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
}
