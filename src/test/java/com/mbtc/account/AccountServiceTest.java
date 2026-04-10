package com.mbtc.account;

import com.mbtc.account.dto.CreateRequest;
import com.mbtc.account.dto.CreateResponse;
import com.mbtc.account.dto.InquiryResponse;
import com.mbtc.account.entity.Account;
import com.mbtc.account.entity.AccountType;
import com.mbtc.account.entity.Customer;
import com.mbtc.account.mapper.CustomerCreateMapper;
import com.mbtc.account.repository.CustomerRepos;
import com.mbtc.account.service.AccountService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

    @Mock private CustomerRepos repo;
    @Mock private CustomerCreateMapper mapper;

    @InjectMocks private AccountService service;

    @Test
    void accountPost() {

        CreateRequest req = new CreateRequest();
        req.setCustomerName("Test");
        req.setCustomerMobile("09081234567");
        req.setCustomerEmail("test@gmail.com");
        req.setAddress1("test");
        req.setAccountType(AccountType.S);

        Customer customer = new Customer();
        customer.setCustomerNumber(123);

        Account account = new Account();

        CreateResponse response = new CreateResponse();
        response.setCustomerNumber(123);
        response.setTransactionStatusCode(201);
        response.setTransactionStatusDescription("Customer account created");

        when(mapper.toCustomer(any(), anyInt())).thenReturn(customer);
        when(mapper.toAccount(any(), anyInt(), any())).thenReturn(account);
        when(repo.save(any())).thenReturn(customer);
       when(mapper.toCreateResponse(any(Customer.class))).thenReturn(response);

        CreateResponse res = service.create(req);

        assertNotNull(res);
        assertEquals(201, res.getTransactionStatusCode());
    }
    @Test
    void postThrowError() {

        CreateRequest req = new CreateRequest();

        when(mapper.toCustomer(any(), anyInt()))
                .thenThrow(new IllegalArgumentException("Invalid input"));

        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class,
                        () -> service.create(req));

        assertEquals("Invalid input", ex.getMessage());
    }
    @Test
    void getAccount() {

        Integer customerNumber = 123;

        Customer customer = new Customer();
        customer.setCustomerNumber(123);
        customer.setCustomerName("Test");

        InquiryResponse response = new InquiryResponse();
        response.setCustomerNumber(123);
        response.setTransactionStatusCode(302);
        response.setTransactionStatusDescription("Customer Account found");

        when(repo.findById(customerNumber))
                .thenReturn(Optional.of(customer));

        when(mapper.toResponse(any(Customer.class)))
                .thenReturn(response);

        InquiryResponse res = service.getCustomerInfo(customerNumber);

        assertNotNull(res);
        assertEquals(302, res.getTransactionStatusCode());
        assertEquals(123, res.getCustomerNumber());
    }
    @Test
    void getAccount_shouldThrowNotFoundException() {

        Integer customerNumber = 999;

        when(repo.findById(customerNumber))
                .thenReturn(Optional.empty());

        RuntimeException ex =
                assertThrows(RuntimeException.class,
                        () -> service.getCustomerInfo(customerNumber));

        assertEquals("Customer not found", ex.getMessage());
    }

}