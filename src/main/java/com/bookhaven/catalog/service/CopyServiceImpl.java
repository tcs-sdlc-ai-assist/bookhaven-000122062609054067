package com.bookhaven.catalog.service;

import com.bookhaven.catalog.dto.CopyDTO;
import com.bookhaven.catalog.dto.CreateCopyRequest;
import com.bookhaven.catalog.entity.Book;
import com.bookhaven.catalog.entity.Copy;
import com.bookhaven.catalog.entity.CopyStatus;
import com.bookhaven.catalog.repository.BookRepository;
import com.bookhaven.catalog.repository.CopyRepository;
import com.bookhaven.exception.ConflictException;
import com.bookhaven.exception.NotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CopyServiceImpl implements CopyService {

    private final CopyRepository copyRepository;
    private final BookRepository bookRepository;

    public CopyServiceImpl(CopyRepository copyRepository, BookRepository bookRepository) {
        this.copyRepository = copyRepository;
        this.bookRepository = bookRepository;
    }

    @Override
    public CopyDTO addCopy(CreateCopyRequest request) {
        Book book = bookRepository.findById(request.bookId())
                .orElseThrow(() -> new NotFoundException("Book not found with id: " + request.bookId()));

        copyRepository.findByBarcode(request.barcode()).ifPresent(existing -> {
            throw new ConflictException("A copy with barcode '" + request.barcode() + "' already exists");
        });

        Copy copy = new Copy(book, request.barcode(), CopyStatus.AVAILABLE);
        Copy saved = copyRepository.save(copy);
        return toDTO(saved);
    }

    @Override
    public CopyDTO updateCopy(Long id, CopyDTO dto) {
        Copy copy = copyRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Copy not found with id: " + id));

        if (dto.barcode() != null && !dto.barcode().isBlank()) {
            copy.setBarcode(dto.barcode());
        }

        Copy saved = copyRepository.save(copy);
        return toDTO(saved);
    }

    @Override
    public void deleteCopy(Long id) {
        Copy copy = copyRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Copy not found with id: " + id));

        if (copy.getStatus() == CopyStatus.ON_LOAN || copy.getStatus() == CopyStatus.RESERVED) {
            throw new ConflictException("Cannot delete copy that is currently on loan or reserved");
        }

        copyRepository.delete(copy);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CopyDTO> getCopiesByBookId(Long bookId) {
        List<Copy> copies = copyRepository.findByBookId(bookId);
        return copies.stream().map(this::toDTO).collect(Collectors.toList());
    }

    private CopyDTO toDTO(Copy copy) {
        return new CopyDTO(
                copy.getId(),
                copy.getBarcode(),
                copy.getStatus().name()
        );
    }
}
