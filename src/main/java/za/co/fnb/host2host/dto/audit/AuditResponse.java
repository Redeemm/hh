package za.co.fnb.host2host.dto.audit;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuditResponse<T> implements Serializable {

    private String statusCode;
    private String statusMessage;
    private LocalDateTime serverTimestamp;
    @Schema(description = "Payload of the response")
    private List<T> data;
}
