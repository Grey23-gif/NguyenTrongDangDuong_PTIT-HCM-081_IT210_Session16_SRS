package com.re.srs.controller;

import com.re.srs.repository.OrderDetailRepository;
import com.re.srs.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class DashboardController {

    private final OrderRepository orderRepository;
    private final OrderDetailRepository orderDetailRepository;

    @GetMapping("/admin/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalRevenue", orderRepository.getTotalRevenue());
        model.addAttribute("topProducts", orderDetailRepository.findTopSellingProducts());
        return "admin/dashboard";
    }
}