package com.bookhaven.lending.service;

import com.bookhaven.catalog.entity.Copy;
import com.bookhaven.catalog.entity.CopyStatus;
import com.bookhaven.catalog.repository.CopyRepository;
import com.bookhaven.exception.AlreadyReturnedException;
import com.bookhaven.exception.CopyUnavailableException;
import com.bookhaven.exception.NotFoundException;
import com.bookhaven.lending.dto.CheckoutRequest;
import com.bookhaven.lending.dto.LoanDTO;
import com.bookhaven.lending.entity.Hold;
import com.bookhaven.lending.entity.HoldStatus;
import com.bookhaven.lending.entity.Loan;
import com.bookhaven.lending.repository.HoldRepository;
import com.bookhaven.lending.repository.LoanRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class LoanServiceImpl implements LoanService {

    private final LoanRepository loanRepository;
    private final CopyRepository copyRepository;
    private final HoldRepository holdRepository;

    public LoanServiceImpl(LoanRepository loanRepository,
                           CopyRepository copyRepository,
                           HoldRepository holdRepository) {
        this.loanRepository = loanRepository;
        this.copyRepository = copyRepository;
        this.holdRepository = holdRepository;
    }

    @Override
    public LoanDTO checkoutCopy(CheckoutRequest request) {
        Copy copy = copyRepository.findById(request.copyId())
                .orElseThrow(() -> new NotFoundException("Copy not found with id: " + request.copyId()));

        if (copy.getStatus() != CopyStatus.AVAILABLE) {
            throw new CopyUnavailableException("Copy is not available for checkout. Current status: " + copy.getStatus());
        }

        copy.setStatus(CopyStatus.ON_LOAN);
        copyRepository.save(copy);

        Loan loan = new Loan(copy, request.memberId(), LocalDate.now(), request.dueAt());
        loan = loanRepository.save(loan);

        return toDTO(loan);
    }

    @Override
    public LoanDTO returnCopy(Long loanId) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new NotFoundException("Loan not found with id: " + loanId));

        if (loan.getReturnedAt() != null) {
            throw new AlreadyReturnedException("Loan has already been returned");
        }

        loan.setReturnedAt(LocalDate.now());

        Copy copy = loan.getCopy();
        List<Hold> activeHolds = holdRepository.findByBookIdAndStatusOrderByQueuedAtAsc(
                copy.getBook().getId(), HoldStatus.ACTIVE);

        if (!activeHolds.isEmpty()) {
            copy.setStatus(CopyStatus.RESERVED);
        } else {
            copy.setStatus(CopyStatus.AVAILABLE);
        }

        copyRepository.save(copy);
        loan = loanRepository.save(loan);

        return toDTO(loan);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LoanDTO> getLoansForMember(Long memberId) {
        return loanRepository.findByMemberId(memberId)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<LoanDTO> getOverdueLoans() {
        return loanRepository.findByReturnedAtIsNullAndDueAtBefore(LocalDate.now())
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    private LoanDTO toDTO(Loan loan) {
        String status;
        if (loan.getReturnedAt() != null) {
            status = "RETURNED";
        } else if (loan.getDueAt().isBefore(LocalDate.now())) {
            status = "OVERDUE";
        } else {
            status = "ACTIVE";
        }

        return new LoanDTO(
                loan.getId(),
                loan.getCopy().getId(),
                loan.getMemberId(),
                loan.getBorrowedAt(),
                loan.getDueAt(),
                loan.getReturnedAt(),
                status
        );
    }
}
