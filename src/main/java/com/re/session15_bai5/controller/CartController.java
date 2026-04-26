package com.re.session15_bai5.controller;

import com.re.session15_bai5.service.VoucherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private VoucherService voucherService;

    @GetMapping
    public String viewCart() {
        return "cart";
    }

    @PostMapping("/apply-voucher")
    public String applyVoucher(@RequestParam Long userId,
                               @RequestParam String code,
                               Model model) {

        try {
            voucherService.applyVoucher(userId, code);
            model.addAttribute("success", "Áp dụng voucher thành công!");

        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }

        return "cart";
    }
}