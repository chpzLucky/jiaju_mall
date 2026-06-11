package com.chpz.furnis.test;

import com.chpz.furnis.entity.Cart;
import com.chpz.furnis.entity.CartItem;
import com.chpz.furnis.entity.Order;
import com.chpz.furnis.service.OrderService;
import com.chpz.furnis.service.impl.OrderServiceImpl;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

public class OrderServiceTest {
    private OrderService orderService = new OrderServiceImpl();
    @Test
    public void saveOrder(){
        Cart cart = new Cart();
        cart.addItem(new CartItem(1,"其貌不扬小毛巾", new BigDecimal(100.0), 2 ,new BigDecimal(200.0)));
        cart.addItem(new CartItem(2,"神乎其神定颜丹", new BigDecimal(200.0), 2 ,new BigDecimal(400.0)));
        String id = orderService.saveOrder(cart, 1);
        System.out.println(id);
    }

    @Test
    public void listOrders(){
        List<Order> orderList = orderService.queryOrdersByMemberId(2);
        for(Order order:orderList){
            System.out.println(order);
        }
    }
}
