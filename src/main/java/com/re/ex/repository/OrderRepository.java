package com.re.ex.repository;

import com.re.ex.entity.Order;
import com.re.ex.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserOrderByCreatedDateDesc(User user);
    List<Order> findAllByOrderByCreatedDateDesc();
}
