package com.mbtc.account.service;

import com.mbtc.account.dto.CreateRequest;
import com.mbtc.account.dto.CreateResponse;
import com.mbtc.account.dto.InquiryResponse;
import com.mbtc.account.entity.Account;
import com.mbtc.account.entity.Customer;
import com.mbtc.account.exception.AccountValidator;
import com.mbtc.account.exception.NotFoundException;
import com.mbtc.account.mapper.CustomerCreateMapper;
import com.mbtc.account.repository.CustomerRepos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Collections;

@Service
public class AccountService {

    @Autowired private CustomerRepos repo;
    @Autowired
    private CustomerCreateMapper mapper;
    @Autowired
    AccountValidator validator;

    public CreateResponse create(CreateRequest req) {
        validator.validate(req);
        Integer custNo = generateCustomerNumber();
        Integer accNo = generateAccountNumber();

        Customer customer = mapper.toCustomer(req, custNo);
        Account account = mapper.toAccount(req, accNo, customer);

        account.setAvailableBalance(BigDecimal.valueOf(500));

        customer.setAccounts(Collections.singletonList(account));

        repo.save(customer);

        return mapper.toCreateResponse(customer);
    }

    public InquiryResponse getCustomerInfo(Integer customerNumber) {

        Customer customer = repo.findById(customerNumber)
                .orElseThrow(() -> new NotFoundException("Customer not found"));

        return mapper.toResponse(customer);
    }

    private Integer generateCustomerNumber() {
        return (int)(Math.random()*90000000)+10000000;
    }

    private Integer generateAccountNumber() {
        return (int)(Math.random()*90000)+10000;
    }
}
