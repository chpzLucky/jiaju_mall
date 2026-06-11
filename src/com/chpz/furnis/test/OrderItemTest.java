package com.chpz.furnis.test;

import com.chpz.furnis.dao.OrderItemDAO;
import com.chpz.furnis.dao.impl.OrderItemDAOImpl;
import com.chpz.furnis.entity.OrderItem;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

public class OrderItemTest {
    private OrderItemDAO orderItemDAO = new OrderItemDAOImpl();
    @Test
    public void saveOrderItem() {
        OrderItem orderItem = new OrderItem(null, "登峰造极小毛球", new BigDecimal(200), 3, new BigDecimal(600), "sn00002");
        orderItemDAO.saveOrderItem(orderItem);

    }
}
