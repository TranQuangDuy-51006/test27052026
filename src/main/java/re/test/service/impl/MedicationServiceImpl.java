package re.test.service.impl;

import re.test.dto.request.MedicationPatchDTO;
import re.test.dto.request.MedicationRequestDTO;
import re.test.dto.response.MedicationResponseDTO;
import re.test.entity.Medication;
import re.test.exception.NotFoundException;
import re.test.repository.MedicationRepository;
import re.test.service.MedicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MedicationServiceImpl implements MedicationService {

    private final MedicationRepository repository;

    @Override
    public MedicationResponseDTO create(MedicationRequestDTO dto) {

        Medication medication = Medication.builder()
                .name(dto.getName())
                .manufacturer(dto.getManufacturer())
                .price(dto.getPrice())
                .status(dto.getStatus())
                .isDeleted(false)
                .build();

        repository.save(medication);

        return mapToDTO(medication);
    }

    @Override
    public Page<MedicationResponseDTO> getAll(String keyword, int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        Page<Medication> medications =
                repository.findByIsDeletedFalseAndNameContainingIgnoreCaseOrManufacturerContainingIgnoreCase(
                        keyword,
                        keyword,
                        pageable
                );

        return medications.map(this::mapToDTO);
    }

    @Override
    public MedicationResponseDTO update(Long id, MedicationRequestDTO dto) {

        Medication medication = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Medication not found"));

        medication.setName(dto.getName());
        medication.setManufacturer(dto.getManufacturer());
        medication.setPrice(dto.getPrice());
        medication.setStatus(dto.getStatus());

        repository.save(medication);

        return mapToDTO(medication);
    }

    @Override
    public MedicationResponseDTO patch(Long id, MedicationPatchDTO dto) {

        Medication medication = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Medication not found"));

        if (dto.getName() != null) {
            medication.setName(dto.getName());
        }

        if (dto.getManufacturer() != null) {
            medication.setManufacturer(dto.getManufacturer());
        }

        if (dto.getPrice() != null) {
            medication.setPrice(dto.getPrice());
        }

        if (dto.getStatus() != null) {
            medication.setStatus(dto.getStatus());
        }

        repository.save(medication);

        return mapToDTO(medication);
    }

    @Override
    public void delete(Long id) {

        Medication medication = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Medication not found"));

        medication.setIsDeleted(true);

        repository.save(medication);
    }

    private MedicationResponseDTO mapToDTO(Medication medication) {

        return MedicationResponseDTO.builder()
                .id(medication.getId())
                .name(medication.getName())
                .manufacturer(medication.getManufacturer())
                .price(medication.getPrice())
                .status(medication.getStatus())
                .build();
    }
}