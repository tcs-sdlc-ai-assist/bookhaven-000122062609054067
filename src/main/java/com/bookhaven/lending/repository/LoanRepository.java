package com.bookhaven.lending.repository;

import com.bookhaven.lending.entity.Loan;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {

    List<Loan> findByMemberId(Long memberId);

    Optional<Loan> findByCopyIdAndReturnedAtIsNull(Long copyId);

    List<Loan> findByReturnedAtIsNullAndDueAtBefore(LocalDate date);
}
