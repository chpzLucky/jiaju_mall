package com.chpz.furnis.test;

import com.chpz.furnis.dao.OrderDAO;
import com.chpz.furnis.dao.impl.OrderDAOImpl;
import com.chpz.furnis.entity.Order;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Date;

public class OrderTest {
    private OrderDAO orderDAO = new OrderDAOImpl();
    @Test
    public void saveOrder() {
        Order order = new Order("sn000002", new Date(), new BigDecimal(200), 0,2);
        orderDAO.saveOrder(order);
    }
}
