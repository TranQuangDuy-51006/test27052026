package re.test.service;


import re.test.dto.request.MedicationPatchDTO;
import re.test.dto.request.MedicationRequestDTO;
import re.test.dto.response.MedicationResponseDTO;
import org.springframework.data.domain.Page;

public interface MedicationService {

    MedicationResponseDTO create(MedicationRequestDTO dto);

    Page<MedicationResponseDTO> getAll(String keyword, int page, int size);

    MedicationResponseDTO update(Long id, MedicationRequestDTO dto);

    MedicationResponseDTO patch(Long id, MedicationPatchDTO dto);

    void delete(Long id);
}