package re.test.dto.request;

import jakarta.validation.constraints.Positive;
import lombok.*;
import re.test.entity.MedicationStatus;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MedicationPatchDTO {

    private String name;

    private String manufacturer;

    @Positive(message = "Price phai lon hon 0")
    private Double price;

    private MedicationStatus status;
}