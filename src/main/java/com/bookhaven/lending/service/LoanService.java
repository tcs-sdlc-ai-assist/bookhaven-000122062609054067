package com.bookhaven.lending.service;

import com.bookhaven.lending.dto.CheckoutRequest;
import com.bookhaven.lending.dto.LoanDTO;

import java.util.List;

public interface LoanService {

    LoanDTO checkoutCopy(CheckoutRequest request);

    LoanDTO returnCopy(Long loanId);

    List<LoanDTO> getLoansForMember(Long memberId);

    List<LoanDTO> getOverdueLoans();
}
