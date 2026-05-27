package re.test.dto.response;

import lombok.*;
import re.test.entity.MedicationStatus;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedicationResponseDTO {

    private Long id;

    private String name;

    private String manufacturer;

    private Double price;

    private MedicationStatus status;
}