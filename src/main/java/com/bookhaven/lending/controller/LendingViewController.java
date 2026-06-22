package com.bookhaven.lending.controller;

import com.bookhaven.lending.dto.CheckoutRequest;
import com.bookhaven.lending.dto.FineDTO;
import com.bookhaven.lending.dto.HoldDTO;
import com.bookhaven.lending.dto.LoanDTO;
import com.bookhaven.lending.service.FineService;
import com.bookhaven.lending.service.HoldService;
import com.bookhaven.lending.service.LoanService;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;

@Controller
public class LendingViewController {

    private final LoanService loanService;
    private final HoldService holdService;
    private final FineService fineService;

    public LendingViewController(LoanService loanService,
                                 HoldService holdService,
                                 FineService fineService) {
        this.loanService = loanService;
        this.holdService = holdService;
        this.fineService = fineService;
    }

    @GetMapping("/lending/loans")
    public String listLoans(@RequestParam(required = false) Long memberId, Model model) {
        List<LoanDTO> loans;
        if (memberId != null) {
            loans = loanService.getLoansForMember(memberId);
        } else {
            loans = loanService.getOverdueLoans();
        }
        model.addAttribute("loans", loans);
        model.addAttribute("memberId", memberId);
        return "lending/loans";
    }

    @GetMapping("/lending/checkout")
    public String checkoutForm(Model model) {
        return "lending/checkout";
    }

    @PreAuthorize("hasRole('STAFF')")
    @PostMapping("/lending/checkout")
    public String checkoutCopy(@RequestParam Long copyId,
                               @RequestParam Long memberId,
                               @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dueAt,
                               RedirectAttributes redirectAttributes) {
        try {
            CheckoutRequest request = new CheckoutRequest(copyId, memberId, dueAt);
            loanService.checkoutCopy(request);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/lending/checkout";
        }
        return "redirect:/lending/loans";
    }

    @GetMapping("/lending/return")
    public String returnForm(Model model) {
        return "lending/return";
    }

    @PreAuthorize("hasRole('STAFF')")
    @PostMapping("/lending/return")
    public String returnCopy(@RequestParam Long loanId,
                             RedirectAttributes redirectAttributes) {
        try {
            loanService.returnCopy(loanId);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/lending/return";
        }
        return "redirect:/lending/loans";
    }

    @GetMapping("/lending/holds")
    public String listHolds(Model model) {
        List<HoldDTO> holds = holdService.getActiveHolds();
        model.addAttribute("holds", holds);
        return "lending/holds";
    }

    @GetMapping("/lending/fines")
    public String listFines(Model model) {
        List<FineDTO> fines = fineService.getUnpaidFines();
        model.addAttribute("fines", fines);
        return "lending/fines";
    }

    @PreAuthorize("hasRole('STAFF')")
    @PostMapping("/lending/fines/{id}/pay")
    public String payFine(@PathVariable Long id) {
        fineService.markFineAsPaid(id);
        return "redirect:/lending/fines";
    }
}
