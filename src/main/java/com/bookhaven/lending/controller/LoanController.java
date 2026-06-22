package com.bookhaven.lending.controller;

import com.bookhaven.lending.dto.CheckoutRequest;
import com.bookhaven.lending.dto.LoanDTO;
import com.bookhaven.lending.service.LoanService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PreAuthorize("hasRole('STAFF')")
    @PostMapping("/loans")
    public ResponseEntity<LoanDTO> checkoutCopy(
            @Valid @RequestBody CheckoutRequest request) {
        LoanDTO loan = loanService.checkoutCopy(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(loan);
    }

    @PreAuthorize("hasRole('STAFF')")
    @PatchMapping("/loans/{id}")
    public ResponseEntity<LoanDTO> returnCopy(@PathVariable Long id) {
        LoanDTO loan = loanService.returnCopy(id);
        return ResponseEntity.ok(loan);
    }

    @GetMapping("/members/{id}/loans")
    public ResponseEntity<List<LoanDTO>> getLoansForMember(@PathVariable Long id) {
        List<LoanDTO> loans = loanService.getLoansForMember(id);
        return ResponseEntity.ok(loans);
    }
}
