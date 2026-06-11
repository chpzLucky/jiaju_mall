package com.chpz.furnis.dao.impl;

import com.chpz.furnis.dao.BasicDAO;
import com.chpz.furnis.dao.OrderDAO;
import com.chpz.furnis.entity.Order;

import java.util.List;

public class OrderDAOImpl extends BasicDAO<Order> implements OrderDAO {
    @Override
    public int saveOrder(Order order) {
        String sql = "insert into `order`(`id`, `create_time`, `price`, `status`, `member_id`) values(?,?,?,?,?);";
        return update(sql,  order.getId(), order.getCreateTime(), order.getPrice(), order.getStatus(), order.getMemberId());
    }

    @Override
    public List<Order> queryOrdersByMemberId(int memberId) {

        String sql = "select `id`, `create_time`, `price`, `status`, `member_id` from `order` where `member_id` = ?;";
        List<Order> orderList = queryMulti(sql, Order.class, memberId);
        return orderList;
    }
}
