package com.bookhaven.catalog.repository;

import com.bookhaven.catalog.entity.Copy;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CopyRepository extends JpaRepository<Copy, Long> {

    List<Copy> findByBookId(Long bookId);

    Optional<Copy> findByBarcode(String barcode);
}
