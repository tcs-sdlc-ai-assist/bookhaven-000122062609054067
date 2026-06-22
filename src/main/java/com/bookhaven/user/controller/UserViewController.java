package com.bookhaven.user.controller;

import com.bookhaven.user.dto.FinesReportDTO;
import com.bookhaven.user.dto.HoldsReportDTO;
import com.bookhaven.user.dto.OverdueReportDTO;
import com.bookhaven.user.dto.UserCreateDTO;
import com.bookhaven.user.dto.UserDTO;
import com.bookhaven.user.dto.UserEditDTO;
import com.bookhaven.user.dto.UserStatusDTO;
import com.bookhaven.user.service.ReportingService;
import com.bookhaven.user.service.UserService;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class UserViewController {

    private final UserService userService;
    private final ReportingService reportingService;

    public UserViewController(UserService userService, ReportingService reportingService) {
        this.userService = userService;
        this.reportingService = reportingService;
    }

    @PreAuthorize("hasRole('STAFF')")
    @GetMapping("/members")
    public String listMembers(Model model) {
        List<UserDTO> users = userService.listUsers();
        model.addAttribute("users", users);
        return "members/list";
    }

    @PreAuthorize("hasRole('STAFF')")
    @GetMapping("/members/new")
    public String newMemberForm(Model model) {
        return "members/form";
    }

    @PreAuthorize("hasRole('STAFF')")
    @PostMapping("/members/save")
    public String saveMember(@RequestParam String name,
                             @RequestParam String email,
                             @RequestParam String password,
                             @RequestParam List<String> roles,
                             RedirectAttributes redirectAttributes) {
        try {
            UserCreateDTO dto = new UserCreateDTO(name, email, password, roles);
            userService.createUser(dto);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/members/new";
        }
        return "redirect:/members";
    }

    @PreAuthorize("hasRole('STAFF')")
    @GetMapping("/members/{id}/edit")
    public String editMemberForm(@PathVariable Long id, Model model) {
        UserDTO user = userService.getUser(id, false);
        model.addAttribute("user", user);
        model.addAttribute("userId", id);
        return "members/form";
    }

    @PreAuthorize("hasRole('STAFF')")
    @PostMapping("/members/{id}/edit")
    public String updateMember(@PathVariable Long id,
                               @RequestParam String name,
                               @RequestParam String email,
                               RedirectAttributes redirectAttributes) {
        try {
            UserEditDTO dto = new UserEditDTO(name, email);
            userService.editUser(id, dto);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/members/" + id + "/edit";
        }
        return "redirect:/members";
    }

    @PreAuthorize("hasRole('STAFF')")
    @PostMapping("/members/{id}/status")
    public String changeStatus(@PathVariable Long id, @RequestParam String status) {
        UserStatusDTO dto = new UserStatusDTO(status);
        userService.changeStatus(id, dto);
        return "redirect:/members";
    }

    @PreAuthorize("hasRole('STAFF')")
    @GetMapping("/reports/overdue")
    public String overdueReport(Model model) {
        OverdueReportDTO report = reportingService.getOverdueReport();
        model.addAttribute("report", report);
        return "reports/overdue";
    }

    @PreAuthorize("hasRole('STAFF')")
    @GetMapping("/reports/fines")
    public String finesReport(Model model) {
        FinesReportDTO report = reportingService.getFinesReport();
        model.addAttribute("report", report);
        return "reports/fines";
    }

    @PreAuthorize("hasRole('STAFF')")
    @GetMapping("/reports/holds")
    public String holdsReport(Model model) {
        HoldsReportDTO report = reportingService.getHoldsReport();
        model.addAttribute("report", report);
        return "reports/holds";
    }
}
