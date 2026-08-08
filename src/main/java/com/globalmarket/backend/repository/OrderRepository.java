package com.globalmarket.backend.repository;

import com.globalmarket.backend.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository 
extends JpaRepository<Order,Long>{

}