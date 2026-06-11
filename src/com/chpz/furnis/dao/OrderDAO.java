package com.chpz.furnis.dao;

import com.chpz.furnis.entity.Order;

import java.util.List;

public interface OrderDAO{

    public int saveOrder(Order order);

    public List<Order> queryOrdersByMemberId(int memberId);
}
