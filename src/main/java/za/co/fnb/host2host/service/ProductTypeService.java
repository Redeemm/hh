package za.co.fnb.host2host.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import za.co.fnb.host2host.dto.producttype.AddProductTypeRequest;
import za.co.fnb.host2host.model.ProductType;
import za.co.fnb.host2host.repository.ProductTypeRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductTypeService {

    private final ProductTypeRepository productTypeRepository;

    public List<ProductType> findAll() {
        return productTypeRepository.findAll();
    }

    public Optional<ProductType> findById(Integer id) {
        return productTypeRepository.findById(id);
    }

    @Transactional
    public ProductType save(AddProductTypeRequest request) {
        ProductType productType = ProductType.builder()
                .name(request.getName())
                .label(request.getLabel())
                .build();

        return productTypeRepository.save(productType);
    }

    @Transactional
    public ProductType update(Integer id, ProductType productType) {
        if (!productTypeRepository.existsById(id)) {
            throw new RuntimeException("ProductType not found with id: " + id);
        }
        productType.setProductTypeId(id);
        return productTypeRepository.save(productType);
    }

    @Transactional
    public void deleteById(Integer id) {
        productTypeRepository.deleteById(id);
    }

    public boolean existsById(Integer id) {
        return productTypeRepository.existsById(id);
    }
}
