package re.test.dto.request;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;
import re.test.entity.MedicationStatus;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MedicationRequestDTO {

    @NotBlank(message = "Name khong duoc de trong")
    private String name;

    @NotBlank(message = "Manufacturer khong duoc de trong")
    private String manufacturer;

    @Positive(message = "Price phai lon hon 0")
    private Double price;

    private MedicationStatus status;
}