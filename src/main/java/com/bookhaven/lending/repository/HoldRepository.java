package com.bookhaven.lending.repository;

import com.bookhaven.lending.entity.Hold;
import com.bookhaven.lending.entity.HoldStatus;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HoldRepository extends JpaRepository<Hold, Long> {

    List<Hold> findByBookIdAndStatusOrderByQueuedAtAsc(Long bookId, HoldStatus status);

    List<Hold> findByMemberId(Long memberId);

    List<Hold> findByStatus(HoldStatus status);
}
