package com.mbtc.account.controller;

import com.mbtc.account.dto.CreateRequest;
import com.mbtc.account.dto.CreateResponse;
import com.mbtc.account.dto.InquiryResponse;
import com.mbtc.account.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/account")
public class AccountController {
    @Autowired
    private AccountService accountService;
    @PostMapping
    public ResponseEntity<CreateResponse> create(
            @Valid @RequestBody CreateRequest req) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(accountService.create(req));
    }

    @GetMapping("/{customerNumber}")
    public ResponseEntity<InquiryResponse> get(@PathVariable Integer customerNumber) {

        return ResponseEntity.status(HttpStatus.FOUND)
                .body(accountService.getCustomerInfo(customerNumber));
    }
}
