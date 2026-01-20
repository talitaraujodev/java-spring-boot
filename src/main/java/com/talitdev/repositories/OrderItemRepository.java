package com.talitdev.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.talitdev.entities.OrderItem;
import com.talitdev.entities.pk.OrderItemPK;

public interface OrderItemRepository extends JpaRepository<OrderItem, OrderItemPK> {
}