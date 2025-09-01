package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.model.CustomerOrder;

public interface OrderRepository extends JpaRepository<CustomerOrder, Long> {
}
