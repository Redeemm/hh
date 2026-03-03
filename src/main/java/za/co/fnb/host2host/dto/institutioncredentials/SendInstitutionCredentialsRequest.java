package za.co.fnb.host2host.dto.institutioncredentials;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SendInstitutionCredentialsRequest implements Serializable {

    @NotNull
    private Integer contactId;
}
