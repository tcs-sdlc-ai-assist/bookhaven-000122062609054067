package com.bookhaven.lending.service;

import com.bookhaven.catalog.entity.Copy;
import com.bookhaven.catalog.entity.CopyStatus;
import com.bookhaven.catalog.repository.CopyRepository;
import com.bookhaven.exception.ConflictException;
import com.bookhaven.exception.NotFoundException;
import com.bookhaven.lending.dto.HoldDTO;
import com.bookhaven.lending.dto.PlaceHoldRequest;
import com.bookhaven.lending.entity.Hold;
import com.bookhaven.lending.entity.HoldStatus;
import com.bookhaven.lending.repository.HoldRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class HoldServiceImpl implements HoldService {

    private final HoldRepository holdRepository;
    private final CopyRepository copyRepository;

    public HoldServiceImpl(HoldRepository holdRepository, CopyRepository copyRepository) {
        this.holdRepository = holdRepository;
        this.copyRepository = copyRepository;
    }

    @Override
    public HoldDTO placeHold(PlaceHoldRequest request) {
        List<Copy> copies = copyRepository.findByBookId(request.bookId());

        if (copies.isEmpty()) {
            throw new NotFoundException("No copies found for book with id: " + request.bookId());
        }

        boolean anyAvailable = copies.stream()
                .anyMatch(copy -> copy.getStatus() == CopyStatus.AVAILABLE);

        if (anyAvailable) {
            throw new ConflictException("Cannot place hold when copies are available");
        }

        Hold hold = new Hold(
                copies.get(0).getBook(),
                request.memberId(),
                Instant.now(),
                HoldStatus.ACTIVE
        );
        hold = holdRepository.save(hold);

        return toDTO(hold);
    }

    @Override
    @Transactional(readOnly = true)
    public List<HoldDTO> getHoldsForBook(Long bookId) {
        return holdRepository.findByBookIdAndStatusOrderByQueuedAtAsc(bookId, HoldStatus.ACTIVE)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<HoldDTO> getActiveHolds() {
        return holdRepository.findByStatus(HoldStatus.ACTIVE)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    private HoldDTO toDTO(Hold hold) {
        return new HoldDTO(
                hold.getId(),
                hold.getBook().getId(),
                hold.getMemberId(),
                hold.getQueuedAt(),
                hold.getStatus().name()
        );
    }
}
