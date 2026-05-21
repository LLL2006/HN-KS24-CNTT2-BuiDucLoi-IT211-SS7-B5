package com.re.ss7b5.service;


import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    public String performTransaction(String walletAddress, double amount) {
        return "Cập nhật giao dịch thành công: " + amount + " USD tới ví " + walletAddress;
    }
}
