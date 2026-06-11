package com.chpz.furnis.dao.impl;

import com.chpz.furnis.dao.BasicDAO;
import com.chpz.furnis.dao.OrderItemDAO;
import com.chpz.furnis.entity.OrderItem;

import java.util.List;

public class OrderItemDAOImpl extends BasicDAO<OrderItem> implements OrderItemDAO {
    @Override
    public int saveOrderItem(OrderItem orderItem) {
        String sql = "INSERT INTO `order_item`(`id`,`name`,`price`,`count`,`total_price`,`order_id`) " +
                "VALUES(?,?,?,?,?,?);";
        return update(sql, orderItem.getId(), orderItem.getName(), orderItem.getPrice(),
                orderItem.getCount(), orderItem.getTotalPrice(), orderItem.getOrderId());
    }

    @Override
    public List<OrderItem> queryOrderItemByOrderId(String orderId) {

        String sql = "select `id`, `name`, `price`, `count`, `total_price`, `order_id` from `order_item` where `order_id` = ?;";
        List<OrderItem> orderItemList = queryMulti(sql, OrderItem.class, orderId);
        return orderItemList;
    }
}
