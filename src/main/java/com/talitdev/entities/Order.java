package com.talitdev.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.talitdev.entities.enums.OrderStatus;
import jakarta.persistence.*;

import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "tb_orders")
public class Order implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Instant moment;

    private Integer status;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private User customer;

    @JsonIgnore
    @OneToMany(mappedBy = "order")
    private Set<OrderItem> items = new HashSet<>();

    @JsonIgnore
    @OneToOne(mappedBy = "order", cascade = CascadeType.ALL)
    private Payment payment;

    public Order() {}

    public Order(Long id, Instant moment, OrderStatus status, User customer) {
        this.id = id;
        this.moment = moment;
        this.customer = customer;
        setStatus(status);
    }

    public Long getId() {
        return id;
    }

    public Instant getMoment() {
        return moment;
    }

    public User getCustomer() {
        return customer;
    }

    public Set<OrderItem> getItems() {
        return items;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public OrderStatus getStatus() {
        return OrderStatus.valueOf(status);
    }

    public void setStatus(OrderStatus status) {
        if (status != null) {
            this.status = status.getCode();
        }
    }

    @JsonIgnore
    public Double getTotal() {
        // Cria uma cópia defensiva antes de iterar para evitar ConcurrentModificationException
        Set<OrderItem> itemsCopy;
        if (items == null || items.isEmpty()) {
            return 0.0;
        }
        try {
            itemsCopy = new HashSet<>(items);
        } catch (Exception e) {
            return 0.0;
        }
        return itemsCopy.stream().mapToDouble(OrderItem::getSubTotal).sum();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Order)) return false;
        Order order = (Order) o;
        return Objects.equals(id, order.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}