package com.mbtc.account.exception;

import com.mbtc.account.dto.CreateRequest;
import org.springframework.stereotype.Component;

@Component
public class AccountValidator {

    public void validate(CreateRequest req) {

        if (req.getCustomerEmail() == null || req.getCustomerEmail().isBlank()) {
            throw new BadRequestException("Email is required field");
        }

        if (req.getCustomerName() == null || req.getCustomerName().isBlank()) {
            throw new BadRequestException("Customer name is required field");
        }
        if (req.getCustomerMobile() == null || req.getCustomerMobile().isBlank()) {
            throw new BadRequestException("Customer mobile is required field");
        }
        if (req.getAddress1() == null || req.getAddress1().isBlank()) {
            throw new BadRequestException("Customer mobile is required field");
        }
        if (req.getAccountType() == null) {
            throw new BadRequestException("Customer mobile is required field");
        }
    }
}
