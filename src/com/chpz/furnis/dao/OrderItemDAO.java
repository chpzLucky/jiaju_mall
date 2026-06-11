package com.chpz.furnis.dao;

import com.chpz.furnis.entity.OrderItem;

import java.util.List;

public interface OrderItemDAO {

    public int saveOrderItem(OrderItem orderItem);

    public List<OrderItem> queryOrderItemByOrderId(String orderId);
}
