package com.bookhaven.catalog.service;

import com.bookhaven.catalog.dto.CopyDTO;
import com.bookhaven.catalog.dto.CreateCopyRequest;

import java.util.List;

public interface CopyService {

    CopyDTO addCopy(CreateCopyRequest request);

    CopyDTO updateCopy(Long id, CopyDTO dto);

    void deleteCopy(Long id);

    List<CopyDTO> getCopiesByBookId(Long bookId);
}
