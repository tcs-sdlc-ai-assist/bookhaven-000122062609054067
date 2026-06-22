package com.bookhaven.lending.service;

import com.bookhaven.lending.dto.HoldDTO;
import com.bookhaven.lending.dto.PlaceHoldRequest;

import java.util.List;

public interface HoldService {

    HoldDTO placeHold(PlaceHoldRequest request);

    List<HoldDTO> getHoldsForBook(Long bookId);

    List<HoldDTO> getActiveHolds();
}
