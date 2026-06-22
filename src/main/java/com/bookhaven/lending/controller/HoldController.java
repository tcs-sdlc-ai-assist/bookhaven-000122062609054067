package com.bookhaven.lending.controller;

import com.bookhaven.lending.dto.HoldDTO;
import com.bookhaven.lending.dto.PlaceHoldRequest;
import com.bookhaven.lending.service.HoldService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/holds")
public class HoldController {

    private final HoldService holdService;

    public HoldController(HoldService holdService) {
        this.holdService = holdService;
    }

    @PostMapping
    public ResponseEntity<HoldDTO> placeHold(
            @Valid @RequestBody PlaceHoldRequest request) {
        HoldDTO hold = holdService.placeHold(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(hold);
    }

    @GetMapping("/book/{bookId}")
    public ResponseEntity<List<HoldDTO>> getHoldsForBook(@PathVariable Long bookId) {
        List<HoldDTO> holds = holdService.getHoldsForBook(bookId);
        return ResponseEntity.ok(holds);
    }
}
