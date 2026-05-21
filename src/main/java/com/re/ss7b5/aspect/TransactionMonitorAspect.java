package com.re.ss7b5.aspect;

import com.re.ss7b5.exception.HighRiskException;
import com.re.ss7b5.exception.InvalidAddressException;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TransactionMonitorAspect {

    @Before("execution(* com.re.ss7b5.service.TransactionService.performTransaction(..))")
    public void validateTransaction(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();

        String walletAddress = (String) args[0];
        double amount = (double) args[1];

        System.out.println("LOG: Đang kiểm tra giao dịch tới ví " + walletAddress + ", số tiền: " + amount);

        if (amount < 0) {
            throw new IllegalArgumentException("Số tiền giao dịch không được âm");
        }

        if (walletAddress == null || walletAddress.length() < 5) {
            throw new InvalidAddressException("Địa chỉ ví nhận không hợp lệ");
        }

        if (amount > 10000) {
            throw new HighRiskException("Giao dịch giá trị lớn cần duyệt thủ công");
        }
    }
}
