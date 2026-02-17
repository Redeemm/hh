package za.co.fnb.host2host.config;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Configuration;
import za.co.fnb.host2host.dto.productservice.ProductServiceResponse;
import za.co.fnb.host2host.model.ProductService;

@Configuration
@RequiredArgsConstructor
public class ModelMapperCustomizer {

    private final ModelMapper modelMapper;

    @PostConstruct
    public void customize(){
        modelMapper.typeMap(ProductService.class, ProductServiceResponse.class)
                .addMapping(src -> src.getProduct().getProductId(),
                        ProductServiceResponse::setProductId);
    }
}

