package za.co.fnb.host2host.config;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Configuration;
import za.co.fnb.host2host.dto.institutioncontact.InstitutionContactResponse;
import za.co.fnb.host2host.dto.institutioncredentials.InstitutionCredentialsResponse;
import za.co.fnb.host2host.dto.productservice.ProductServiceResponse;
import za.co.fnb.host2host.model.InstitutionContact;
import za.co.fnb.host2host.model.InstitutionCredential;
import za.co.fnb.host2host.model.ProductService;
import za.co.fnb.host2host.service.InstitutionCredentialsService;

@Configuration
@RequiredArgsConstructor
public class ModelMapperCustomizer {

    private final ModelMapper modelMapper;

    @PostConstruct
    public void customize(){

        modelMapper.typeMap(ProductService.class, ProductServiceResponse.class)
                .addMapping(src -> src.getProduct().getProductId(),
                        ProductServiceResponse::setProductId);

        modelMapper.typeMap(InstitutionCredential.class,InstitutionCredentialsResponse.class)
                .addMapping(src -> src.getInstitution().getInstitutionId(),
                        InstitutionCredentialsResponse::setInstitutionId);

        modelMapper.typeMap(InstitutionContact.class, InstitutionContactResponse.class)
                .addMapping(src -> src.getInstitution().getInstitutionId(),
                        InstitutionContactResponse::setInstitutionId);
    }
}

