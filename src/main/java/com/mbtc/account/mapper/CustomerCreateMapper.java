package com.mbtc.account.mapper;

import com.mbtc.account.dto.AccountDto;
import com.mbtc.account.dto.CreateRequest;
import com.mbtc.account.dto.CreateResponse;
import com.mbtc.account.dto.InquiryResponse;
import com.mbtc.account.entity.Account;
import com.mbtc.account.entity.Customer;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class CustomerCreateMapper {

    public Customer toCustomer(CreateRequest request, Integer customerNumber) {

        Customer customer = new Customer();
        customer.setCustomerNumber(customerNumber);
        customer.setCustomerName(request.getCustomerName());
        customer.setCustomerMobile(request.getCustomerMobile());
        customer.setCustomerEmail(request.getCustomerEmail());
        customer.setAddress1(request.getAddress1());
        customer.setAddress2(request.getAddress2());
        customer.setAccountType(request.getAccountType());

        return customer;
    }

    public Account toAccount(CreateRequest request, Integer accountNumber, Customer customer) {

        Account account = new Account();
        account.setAccountNumber(accountNumber);
        account.setAccountType(request.getAccountType());
        account.setCustomer(customer);

        return account;
    }

    public CreateResponse toCreateResponse(Customer customer) {

        CreateResponse response = new CreateResponse();
        response.setCustomerNumber(customer.getCustomerNumber());
        response.setTransactionStatusCode(201);
        response.setTransactionStatusDescription("Customer account created");

        return response;
    }
    public InquiryResponse toResponse(Customer customer) {

        InquiryResponse response = new InquiryResponse();

        response.setCustomerNumber(customer.getCustomerNumber());
        response.setCustomerName(customer.getCustomerName());
        response.setCustomerMobile(customer.getCustomerMobile());
        response.setCustomerEmail(customer.getCustomerEmail());
        response.setAddress1(customer.getAddress1());
        response.setAddress2(customer.getAddress2());

        List<AccountDto> accounts = mapAccounts(customer.getAccounts());
        response.setAccounts(accounts);

        response.setTransactionStatusCode(302);
        response.setTransactionStatusDescription("Customer Account found");

        return response;
    }

    private List<AccountDto> mapAccounts(List<Account> accounts) {

        if (accounts == null) return Collections.emptyList();

        return accounts.stream().map(acc -> {
            AccountDto dto = new AccountDto();
            dto.setAccountNumber(acc.getAccountNumber());
            dto.setAccountType(acc.getAccountType().name());
            dto.setAvailableBalance(acc.getAvailableBalance());
            return dto;
        }).collect(Collectors.toList());
    }
}