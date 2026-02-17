package za.co.fnb.host2host.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import za.co.fnb.host2host.dto.institutionproductservice.AddInstitutionProductServiceRequest;
import za.co.fnb.host2host.dto.institutionproductservice.InstitutionProductServiceListParams;
import za.co.fnb.host2host.dto.institutionproductservice.InstitutionProductServiceResponse;
import za.co.fnb.host2host.dto.institutionproductservice.UpdateInstitutionProductServiceRequest;
import za.co.fnb.host2host.model.Institution;
import za.co.fnb.host2host.model.InstitutionProductService;
import za.co.fnb.host2host.model.Product;
import za.co.fnb.host2host.model.ProductService;
import za.co.fnb.host2host.repository.InstitutionProductServiceRepository;
import za.co.fnb.host2host.repository.InstitutionRepository;
import za.co.fnb.host2host.repository.ProductRepository;
import za.co.fnb.host2host.repository.ProductServiceRepository;
import za.co.fnb.host2host.spec.InstitutionProductServiceSpecification;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class InstitutionProductServiceService {

    private final InstitutionProductServiceRepository institutionProductServiceRepository;
    private final InstitutionRepository institutionRepository;
    private final ProductServiceRepository productServiceRepository;
    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;

    public List<InstitutionProductServiceResponse> findAll(InstitutionProductServiceListParams params) {
        // Build specifications
        Specification<InstitutionProductService> spec = InstitutionProductServiceSpecification.hasInstitutionId(params.getInstitutionId())
                .and(InstitutionProductServiceSpecification.hasServiceId(params.getServiceId()))
                .and(InstitutionProductServiceSpecification.hasProductId(params.getProductId()))
                .and(InstitutionProductServiceSpecification.hasStatus(params.getStatus()));

        // Build pageable
        List<InstitutionProductService> services;
        if (params.getPage() != null && params.getLimit() != null) {
            Pageable pageable = PageRequest.of(
                    params.getPage(),
                    params.getLimit(),
                    Sort.by("institutionProductServiceId").descending()
            );
            services = institutionProductServiceRepository.findAll(spec, pageable).getContent();
        } else {
            services = institutionProductServiceRepository.findAll(spec, Sort.by("institutionProductServiceId").descending());
        }

        return services.stream()
                .map(service -> modelMapper.map(service, InstitutionProductServiceResponse.class))
                .toList();
    }

    public InstitutionProductServiceResponse save(AddInstitutionProductServiceRequest request) {
        Institution institution = institutionRepository.findById(request.getInstitutionId())
                .orElseThrow(() -> new RuntimeException("Institution not found with id: " + request.getInstitutionId()));

        ProductService productService = productServiceRepository.findById(request.getServiceId())
                .orElseThrow(() -> new RuntimeException("ProductService not found with id: " + request.getServiceId()));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + request.getProductId()));

        InstitutionProductService institutionProductService = InstitutionProductService.builder()
                .institution(institution)
                .service(productService)
                .product(product)
                .status(request.getStatus())
                .build();

        var created = institutionProductServiceRepository.save(institutionProductService);

        return modelMapper.map(created, InstitutionProductServiceResponse.class);
    }

    public InstitutionProductServiceResponse update(Integer id, UpdateInstitutionProductServiceRequest request) {
        InstitutionProductService institutionProductService = this.get(id);

        if (request.getInstitutionId() != null) {
            Institution institution = institutionRepository.findById(request.getInstitutionId())
                    .orElseThrow(() -> new RuntimeException("Institution not found with id: " + request.getInstitutionId()));
            institutionProductService.setInstitution(institution);
        }
        if (request.getServiceId() != null) {
            ProductService productService = productServiceRepository.findById(request.getServiceId())
                    .orElseThrow(() -> new RuntimeException("ProductService not found with id: " + request.getServiceId()));
            institutionProductService.setService(productService);
        }
        if (request.getProductId() != null) {
            Product product = productRepository.findById(request.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found with id: " + request.getProductId()));
            institutionProductService.setProduct(product);
        }
        if (request.getStatus() != null) {
            institutionProductService.setStatus(request.getStatus());
        }

        return modelMapper.map(institutionProductService, InstitutionProductServiceResponse.class);
    }

    public InstitutionProductServiceResponse getById(Integer id) {
        InstitutionProductService institutionProductService = this.get(id);
        return modelMapper.map(institutionProductService, InstitutionProductServiceResponse.class);
    }

    private InstitutionProductService get(Integer id) {
        return institutionProductServiceRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("InstitutionProductService not found with id: " + id));
    }
}
