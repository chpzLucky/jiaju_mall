package com.chpz.furnis.service.impl;

import com.chpz.furnis.dao.FurnishDAO;
import com.chpz.furnis.dao.OrderDAO;
import com.chpz.furnis.dao.OrderItemDAO;
import com.chpz.furnis.dao.impl.FurnishDAOImpl;
import com.chpz.furnis.dao.impl.OrderDAOImpl;
import com.chpz.furnis.dao.impl.OrderItemDAOImpl;
import com.chpz.furnis.entity.*;
import com.chpz.furnis.service.OrderService;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

public class OrderServiceImpl implements OrderService {

    private OrderDAO orderDAO = new OrderDAOImpl();
    private OrderItemDAO orderItemDAO = new OrderItemDAOImpl();
    private FurnishDAO  furnishDAO = new FurnishDAOImpl();
    @Override
    public String saveOrder(Cart cart, int memberId) {
        String orderId =  System.currentTimeMillis()+ "" + memberId;
        Order order = new Order(orderId, new Date(), cart.getCartTotalPrice(), 0, memberId);
        orderDAO.saveOrder(order);

        HashMap<Integer, CartItem> cartItems = cart.getItems();
        Set<Integer> keys = cartItems.keySet();
        for (Integer id : keys) {
            CartItem cartItem = cartItems.get(id);
            OrderItem orderItem = new OrderItem(null, cartItem.getName(), cartItem.getPrice(),
                    cartItem.getCount(), cartItem.getTotalPrice(), orderId);
            orderItemDAO.saveOrderItem(orderItem);

            //更新furnish的字段：sales，stock
            Furnish furnish = furnishDAO.queryFurnishById(id);
            furnish.setSales(furnish.getSales() + cartItem.getCount());
            furnish.setStock(furnish.getStock() - cartItem.getCount());
            furnishDAO.updateFurnish(furnish);
        }
        cart.clear();
        return orderId;
    }

    @Override
    public List<Order> queryOrdersByMemberId(int memberId) {
        List<Order> orderList = orderDAO.queryOrdersByMemberId(memberId);
        return orderList;
    }

    @Override
    public List<OrderItem> queryOrderItemsByOrderId(String orderId) {
        List<OrderItem> orderItems = orderItemDAO.queryOrderItemByOrderId(orderId);
        return orderItems;
    }


}
