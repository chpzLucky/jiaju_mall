package com.chpz.furnis.service;

import com.chpz.furnis.entity.Cart;
import com.chpz.furnis.entity.Order;
import com.chpz.furnis.entity.OrderItem;

import java.util.List;

public interface OrderService {
    public String saveOrder(Cart cart, int memberId);

    public List<Order> queryOrdersByMemberId(int memberId);

    public List<OrderItem> queryOrderItemsByOrderId(String orderId);
}
