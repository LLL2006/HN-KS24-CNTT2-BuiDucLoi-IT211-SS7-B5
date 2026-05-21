package com.re.ss7b5.controller;

import com.re.ss7b5.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping
    public ResponseEntity<String> performTransaction(@RequestParam String walletAddress,
                                                     @RequestParam double amount) {
        return new ResponseEntity<>(
                transactionService.performTransaction(walletAddress, amount),
                HttpStatus.OK
        );
    }
}
