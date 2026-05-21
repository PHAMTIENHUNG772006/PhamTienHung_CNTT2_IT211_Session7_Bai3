package com.re.session7.controller;

import com.re.session7.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transaction")
@RequiredArgsConstructor
public class TransactionController {
    private final TransactionService transactionService;

    @GetMapping("/withdraw")
    public String withdraw(@RequestParam double amount,
                           @RequestParam String otp) {
        return transactionService.withdraw(amount, otp);
    }

    @GetMapping("/transfer")
    public String transfer(@RequestParam String toUser,
                           @RequestParam double amount,
                           @RequestParam String otp ) {
        return transactionService.transfer(toUser, amount, otp);
    }
}

