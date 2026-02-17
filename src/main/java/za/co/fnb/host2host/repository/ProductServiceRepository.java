package za.co.fnb.host2host.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import za.co.fnb.host2host.model.ProductService;

import java.util.Optional;

@Repository
public interface ProductServiceRepository extends JpaRepository<ProductService, Integer>, JpaSpecificationExecutor<ProductService> {

    Optional<ProductService> findByCode(String code);

    Page<ProductService> findAllByProduct_ProductId(Integer productId, Pageable pageable);
}
