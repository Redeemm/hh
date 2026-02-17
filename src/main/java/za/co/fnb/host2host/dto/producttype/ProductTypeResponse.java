package za.co.fnb.host2host.dto.producttype;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class ProductTypeResponse {

    private Integer productTypeId;

    private String name;

    private String label;

    private LocalDateTime createdAt;

    private LocalDateTime lastUpdated;
}
