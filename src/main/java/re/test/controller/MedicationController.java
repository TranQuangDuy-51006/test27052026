package re.test.controller;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import re.test.dto.request.MedicationPatchDTO;
import re.test.dto.request.MedicationRequestDTO;
import re.test.dto.response.MedicationResponseDTO;
import re.test.service.MedicationService;

@RestController
@RequestMapping("/api/v1/medications")
@RequiredArgsConstructor
public class MedicationController {

    private final MedicationService medicationService;

    @PostMapping
    public MedicationResponseDTO create(
            @Valid @RequestBody MedicationRequestDTO dto
    ) {
        return medicationService.create(dto);
    }

    @GetMapping
    public Page<MedicationResponseDTO> getAll(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        return medicationService.getAll(keyword, page, size);
    }

    @PutMapping("/{id}")
    public MedicationResponseDTO update(
            @PathVariable Long id,
            @Valid @RequestBody MedicationRequestDTO dto
    ) {
        return medicationService.update(id, dto);
    }

    @PatchMapping("/{id}")
    public MedicationResponseDTO patch(
            @PathVariable Long id,
            @Valid @RequestBody MedicationPatchDTO dto
    ) {
        return medicationService.patch(id, dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {

        medicationService.delete(id);

        return "Delete success";
    }
}