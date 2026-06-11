package com.chpz.furnis.web;

import com.chpz.furnis.entity.Cart;
import com.chpz.furnis.entity.Member;
import com.chpz.furnis.entity.Order;
import com.chpz.furnis.entity.OrderItem;
import com.chpz.furnis.service.OrderService;
import com.chpz.furnis.service.impl.OrderServiceImpl;
import com.chpz.furnis.utils.DataUtils;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

public class OrderServlet extends BasicServlet {

    private OrderService orderService = new OrderServiceImpl();

    protected void saveOrder(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        Cart cart = (Cart) req.getSession().getAttribute("cart");
        Member member = (Member) req.getSession().getAttribute("member");
        if (null == cart || cart.isEmpty()) {
            req.getRequestDispatcher("/index.jsp").forward(req, resp);
            return;
        }
        if (null == member) {
            req.getRequestDispatcher("/views/member/login.jsp").forward(req, resp);
            return;
        }

        String orderId = orderService.saveOrder(cart, member.getId());
        req.getSession().setAttribute("orderId", orderId);
        resp.sendRedirect(req.getContextPath() + "/views/order/checkout.jsp");
    }

    protected void showOrders(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Member member = (Member) req.getSession().getAttribute("member");
        if (null == member) {
            req.getRequestDispatcher("/views/member/login.jsp").forward(req, resp);
            return;
        }
        Integer id = member.getId();
        List<Order> orders = orderService.queryOrdersByMemberId(id);
        req.setAttribute("orders", orders);
        req.getRequestDispatcher("/views/order/order.jsp").forward(req, resp);
    }

    protected void showOrderItems(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String orderId = req.getParameter("orderId");
        List<OrderItem> orderItems = orderService.queryOrderItemsByOrderId(orderId);
        int totalOrderItemCount = 0;
        BigDecimal totalOrderItemPrice = BigDecimal.ZERO;
        for (OrderItem orderItem : orderItems) {
            totalOrderItemCount += orderItem.getCount() == null ? 0 : orderItem.getCount();
            if (orderItem.getTotalPrice() != null) {
                totalOrderItemPrice = totalOrderItemPrice.add(orderItem.getTotalPrice());
            }
//            totalOrderItemCount += orderItem.getCount() == null ? 0 : orderItem.getCount();
//            if (orderItem.getTotalPrice() != null) {
//                totalOrderItemPrice = totalOrderItemPrice.add(orderItem.getTotalPrice());
//            }
        }
        req.setAttribute("orderItems", orderItems);
        req.setAttribute("totalOrderItemPrice", totalOrderItemPrice);
        req.setAttribute("totalOrderItemCount", totalOrderItemCount);
        req.getRequestDispatcher("/views/order/order_detail.jsp").forward(req, resp);
    }
}
