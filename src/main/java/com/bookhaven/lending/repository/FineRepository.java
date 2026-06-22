package com.bookhaven.lending.repository;

import com.bookhaven.lending.entity.Fine;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FineRepository extends JpaRepository<Fine, Long> {

    List<Fine> findByLoanMemberId(Long memberId);

    List<Fine> findByPaidFalse();
}
