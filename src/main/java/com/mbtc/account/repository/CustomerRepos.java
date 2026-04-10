package com.mbtc.account.repository;

import com.mbtc.account.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepos extends JpaRepository<Customer, Integer> {
}
