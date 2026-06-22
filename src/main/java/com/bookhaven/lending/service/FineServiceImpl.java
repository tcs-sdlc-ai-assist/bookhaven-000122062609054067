package com.bookhaven.lending.service;

import com.bookhaven.exception.NotFoundException;
import com.bookhaven.lending.dto.FineDTO;
import com.bookhaven.lending.entity.Fine;
import com.bookhaven.lending.repository.FineRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class FineServiceImpl implements FineService {

    private final FineRepository fineRepository;

    public FineServiceImpl(FineRepository fineRepository) {
        this.fineRepository = fineRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<FineDTO> getFinesForMember(Long memberId) {
        return fineRepository.findByLoanMemberId(memberId)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public FineDTO markFineAsPaid(Long fineId) {
        Fine fine = fineRepository.findById(fineId)
                .orElseThrow(() -> new NotFoundException("Fine not found with id: " + fineId));

        fine.setPaid(true);
        fine = fineRepository.save(fine);

        return toDTO(fine);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FineDTO> getUnpaidFines() {
        return fineRepository.findByPaidFalse()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    private FineDTO toDTO(Fine fine) {
        return new FineDTO(
                fine.getId(),
                fine.getLoan().getId(),
                fine.getAmountMinor(),
                fine.isPaid()
        );
    }
}
